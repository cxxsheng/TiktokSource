package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15pD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20679215pD implements InterfaceC1752960vbn, ByteXGenericLifecycleObserver {
    public static List<IMContact> b;
    public static int g;
    public static int h;
    public static final C20679215pD a = new C20679215pD();
    public static String c = "";
    public static final CompositeDisposable d = new CompositeDisposable();
    public static boolean e = true;
    public static String f = "";
    public static String i = "";
    public static String j = "click_share_panel_button";

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            clear();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void clear() {
        LIZ();
        d.clear();
    }

    public final void LIZ() {
        c = "";
        b = null;
        i = "";
        j = "click_share_panel_button";
        e = true;
        f = "";
        g = 0;
        h = 0;
    }

    public static void LIZIZ(Context context) {
        String str = f;
        if (!e) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f11313e).show();
        } else if (!TextUtils.isEmpty(str)) {
            DmtToast.makeNeutralToast(context, str).show();
        }
        e = true;
        g = 0;
        h = 0;
    }

    @Override // X.InterfaceC1752960vbn
    public final void LJ(Context context, IMContact group, String msg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(msg, "msg");
        e = false;
        LIZJ(context, group, null, msg);
    }

    @Override // X.InterfaceC1752960vbn
    public final void LIZLLL(Context context, List<IMContact> memberList, boolean z, String msg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJJLIIIIJ(context, msg, memberList);
            return;
        }
        String str = c;
        h = memberList.size() - 1;
        for (IMContact iMContact : memberList) {
            if (iMContact instanceof IMUser) {
                String secUid = iMContact.getSecUid();
                if (secUid == null) {
                    secUid = "";
                }
                TextUtils.isEmpty(secUid);
            } else if (iMContact instanceof IMConversation) {
                e = false;
                LIZJ(context, iMContact, null, str);
            }
        }
    }

    public static void LIZJ(Context context, final IMContact iMContact, final Room room, String str) {
        String idStr;
        String idString;
        String secUid;
        String nickName;
        long acquaintanceStatus;
        User owner;
        User owner2;
        User owner3;
        User owner4;
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.LIZ = "live";
        builder.LJIIJJI = true;
        if (room == null || (idStr = room.getIdStr()) == null) {
            idStr = "";
        }
        builder.LIZIZ = idStr;
        Bundle bundle = builder.LJIIJ;
        String idString2 = null;
        if (room != null && (owner4 = room.getOwner()) != null) {
            idString = owner4.getIdString();
        } else {
            idString = null;
        }
        bundle.putString("live_id", idString);
        if (room != null && (owner3 = room.getOwner()) != null) {
            secUid = owner3.getSecUid();
        } else {
            secUid = null;
        }
        bundle.putString("sec_user_id", secUid);
        if (room != null && (owner2 = room.getOwner()) != null) {
            nickName = owner2.getNickName();
        } else {
            nickName = null;
        }
        bundle.putString("author_name", nickName);
        if (room != null) {
            acquaintanceStatus = room.getAcquaintanceStatus();
        } else {
            acquaintanceStatus = 0;
        }
        bundle.putLong("feed_live_share_privacy", acquaintanceStatus);
        HashMap map = new HashMap();
        map.put("function_type", "co_play_watch");
        if (room != null && (owner = room.getOwner()) != null) {
            idString2 = owner.getIdString();
        }
        map.put("user_type", C19273010Ll.LIZIZ(idString2));
        bundle.putSerializable("biz_report_params", map);
        IMProxy.get().getShareService().LJJIJ(context, iMContact, new SharePackage(builder), new Callback() { // from class: X.15pE
            /* JADX WARN: Removed duplicated region for block: B:29:0x0060 A[PHI: r7
              0x0060: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:14:0x0023, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run(java.lang.Object r13) {
                /*
                    r12 = this;
                    java.lang.Boolean r13 = (java.lang.Boolean) r13
                    boolean r0 = r13.booleanValue()
                    if (r0 == 0) goto L51
                    com.ss.android.ugc.aweme.im.service.model.IMContact r1 = r1
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r2
                    if (r0 == 0) goto L16
                    java.lang.String r6 = r0.getOwnerUserIdString()
                    if (r6 != 0) goto L18
                L16:
                    java.lang.String r6 = "0"
                L18:
                    java.lang.String r3 = ""
                    if (r0 == 0) goto L22
                    java.lang.String r7 = r0.getIdStr()
                    if (r7 != 0) goto L60
                L22:
                    r7 = r3
                    if (r0 != 0) goto L60
                    r8 = 2
                L27:
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
                    if (r0 == 0) goto L5e
                    r0 = r1
                    com.ss.android.ugc.aweme.im.service.model.IMConversation r0 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r0
                    java.lang.String r4 = r0.getConversationId()
                    java.lang.String r0 = "getConversationId(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
                L37:
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
                    if (r0 == 0) goto L52
                    r2 = 1
                    com.ss.android.ugc.aweme.im.service.model.IMUser r1 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r1
                    java.lang.String r0 = r1.getUid()
                    if (r0 == 0) goto L45
                    r3 = r0
                L45:
                    java.lang.String r5 = X.C20679215pD.i
                    java.lang.String r11 = X.C20679215pD.j
                    r10 = r6
                    X.C19273010Ll.LJIIIIZZ(r2, r3, r4, r5, r6, r7, r8, r10, r11)
                L4d:
                    java.lang.String r0 = "click_share_button"
                    X.C20679215pD.j = r0
                L51:
                    return
                L52:
                    r2 = 0
                    java.lang.String r3 = ""
                    java.lang.String r5 = X.C20679215pD.i
                    java.lang.String r11 = X.C20679215pD.j
                    r10 = r6
                    X.C19273010Ll.LJIIIIZZ(r2, r3, r4, r5, r6, r7, r8, r10, r11)
                    goto L4d
                L5e:
                    r4 = r3
                    goto L37
                L60:
                    long r8 = r0.getAcquaintanceStatus()
                    goto L27
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20679315pE.run(java.lang.Object):void");
            }
        });
        if (!TextUtils.isEmpty(str)) {
            if (iMContact instanceof IMUser) {
                IMProxy.get().getMessageService().LJIIZILJ(((IMUser) iMContact).getUid(), str);
            } else if (iMContact instanceof IMConversation) {
                IMProxy.get().getMessageService().LJIIJJI(((IMConversation) iMContact).getConversationId(), str);
            }
        }
        int i2 = g;
        if (i2 == h) {
            LIZIZ(context);
        } else {
            g = i2 + 1;
        }
    }
}
