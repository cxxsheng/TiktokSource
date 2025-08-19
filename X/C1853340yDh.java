package X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionRedDotViewStub;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853340yDh extends RecyclerView.ViewHolder {
    public final View a;
    public final AvatarImageView b;
    public final ImageView c;
    public final FrameLayout d;
    public final DuxBadgeView e;
    public final AppCompatTextView f;
    public Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> g;
    public C1853330yDg h;

    public final void h2(C1853330yDg sessionState) {
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        int i = sessionState.LIZLLL;
        String str = "";
        if (i != 0) {
            if (i == 20) {
                AvatarImageView avatarImageView = this.b;
                AppImageUri appImageUri = sessionState.LJFF;
                String str2 = sessionState.LJ;
                if (str2 != null) {
                    str = str2;
                }
                ImFrescoHelper.LJIIL(avatarImageView, appImageUri, str, R.drawable.__res_0x7f082898);
                return;
            }
            return;
        }
        AvatarImageView avatarImageView2 = this.b;
        AppImageUri appImageUri2 = sessionState.LJFF;
        String str3 = sessionState.LJ;
        if (str3 != null) {
            str = str3;
        }
        ImFrescoHelper.LJIIL(avatarImageView2, appImageUri2, str, R.drawable.im_ic_img_signin_defaultavatar);
    }

    public final void i2(int i) {
        if (i > 0) {
            FrameLayout frameLayout = this.d;
            if (frameLayout != null) {
                C1707880uR5.LJFF(frameLayout);
            }
            DuxBadgeView duxBadgeView = this.e;
            if (duxBadgeView != null) {
                C1707880uR5.LJFF(duxBadgeView);
            }
            DuxBadgeView duxBadgeView2 = this.e;
            if (duxBadgeView2 != null) {
                if (i > 99) {
                    i = 99;
                }
                duxBadgeView2.setCount(i);
                SessionRedDotViewStub.Companion.LIZ(duxBadgeView2, String.valueOf(i));
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.d;
        if (frameLayout2 != null) {
            C1707880uR5.LIZLLL(frameLayout2);
        }
        DuxBadgeView duxBadgeView3 = this.e;
        if (duxBadgeView3 == null) {
            return;
        }
        C1707880uR5.LIZLLL(duxBadgeView3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1853340yDh(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h_8);
        AvatarImageView avatarImageView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l91);
        this.b = avatarImageView;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l9c);
        this.c = imageView;
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfq);
        this.e = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfr);
        this.f = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfx);
        if (avatarImageView != null) {
            avatarImageView.getHierarchy().setFailureImage(R.drawable.im_ic_img_signin_defaultavatar);
            avatarImageView.getHierarchy().setPlaceholderImage(R.drawable.im_header_loading);
        }
        C1720520ulT.LJ(4.0f, imageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new DebounceOnClickListener() { // from class: X.0khy
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (C1373505Ja.LIZIZ(v, 300L)) {
                    IMLog.i("msg_split isDoubleClick familiar top view ");
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("position", String.valueOf(this.a.getAdapterPosition()));
                linkedHashMap.put("from_homepage_familiar", ProfileManager.VERSION);
                C1853340yDh c1853340yDh = this.a;
                Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5 = c1853340yDh.g;
                if (function5 != null) {
                    View itemView2 = c1853340yDh.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    function5.invoke(itemView2, v, Integer.valueOf(this.a.getAdapterPosition()), 1, linkedHashMap);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, new View.OnLongClickListener() { // from class: X.050k
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13251050k.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC13251050k viewOnLongClickListenerC13251050k, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC13251050k.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.spl15.FamiliarTopViewHolder$initListener$2", "com_ss_android_ugc_aweme_im_sdk_relations_split_FamiliarTopViewHolder$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC13251050k.getClass();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }
}
