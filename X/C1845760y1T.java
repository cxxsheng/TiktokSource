package X;

import Y.ACListenerS43S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.share.ShareTipsCallBack;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal.ShareStateRecordCache;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.widget.ImShareDialog;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.TipShowMoment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0y1T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845760y1T {
    public static boolean LIZ(SharePackage sharePackage) {
        if (sharePackage == null) {
            return false;
        }
        return TextUtils.equals(sharePackage.getExtras().getString("key_share_panel_cover_replace", ""), "live_pk");
    }

    public static ImBulletViewContent LIZIZ(SharePackage sharePackage) {
        JSONObject jSONObjectOptJSONObject;
        String string = sharePackage.getExtras().getString("im_extra");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.optInt("msgType") != 110 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("msgContent")) == null) {
                return null;
            }
            return (ImBulletViewContent) GsonUtil.LIZLLL(GsonUtil.LJIIJ(jSONObjectOptJSONObject), ImBulletViewContent.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sha.h.ShareHelper", "parseBulletContentForCommon", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJ(th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.content.Intent r12, com.ss.android.ugc.aweme.im.sdk.service.PublishImShare.AnonymousClass1 r13) {
        /*
            if (r12 == 0) goto L9c
            android.os.Bundle r0 = r12.getExtras()
            if (r0 == 0) goto L9c
            android.os.Bundle r1 = r12.getExtras()
            java.lang.String r0 = "conversation_ids"
            java.lang.String[] r2 = r1.getStringArray(r0)
            if (r2 == 0) goto L9c
            int r0 = r2.length
            if (r0 <= 0) goto L9c
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r10 = r0.LJJLIIIJILLIZJL(r12)
            if (r10 != 0) goto L22
            return
        L22:
            java.lang.String r0 = "text_content"
            java.lang.String r9 = r1.getString(r0)
            java.util.UUID r0 = java.util.UUID.randomUUID()
            r0.toString()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.lang.String r0 = "edit_page_share_contactS"
            java.io.Serializable r4 = r1.getSerializable(r0)
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.im.service.model.IMContact[]
            r3 = 0
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.im.service.model.IMContact[] r4 = (com.ss.android.ugc.aweme.im.service.model.IMContact[]) r4
            int r0 = r4.length
            if (r0 <= 0) goto L56
            int r2 = r4.length
        L45:
            if (r3 >= r2) goto L6e
            r1 = r4[r3]
            if (r1 == 0) goto L53
            r8.add(r1)
            com.ss.android.ugc.aweme.im.service.security.LinkScene r0 = com.ss.android.ugc.aweme.im.service.security.LinkScene.OUT_SHARE
            X.C1744080vNT.LJI(r1, r10, r0)
        L53:
            int r3 = r3 + 1
            goto L45
        L56:
            int r0 = r2.length
            if (r3 >= r0) goto L9d
            com.ss.android.ugc.aweme.im.service.model.IMConversation r1 = new com.ss.android.ugc.aweme.im.service.model.IMConversation
            r1.<init>()
            r0 = r2[r3]
            r1.setConversationId(r0)
            r8.add(r1)
            com.ss.android.ugc.aweme.im.service.security.LinkScene r0 = com.ss.android.ugc.aweme.im.service.security.LinkScene.OUT_SHARE
            X.C1744080vNT.LJI(r1, r10, r0)
            int r3 = r3 + 1
            goto L56
        L6e:
            android.app.Activity r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            if (r0 == 0) goto L9d
            com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams r1 = new com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams
            android.view.Window r0 = r0.getWindow()
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
            r3 = 0
            com.ss.android.ugc.aweme.sharer.ui.TipShowMoment r0 = com.ss.android.ugc.aweme.sharer.ui.TipShowMoment.ON_SHARE_START
            int r0 = r0.getValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r4 = r3
            r5 = r3
            r6 = r3
            r1.<init>(r2, r3, r4, r5, r6, r7)
        L8f:
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent r11 = r0.LJJJLIIL(r12)
            r12 = r13
            r13 = r1
            LJFF(r8, r9, r10, r11, r12, r13)
        L9c:
            return
        L9d:
            r1 = 0
            goto L8f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1845760y1T.LIZLLL(android.content.Intent, com.ss.android.ugc.aweme.im.sdk.service.PublishImShare$sendMediaMsg$1):void");
    }

    public static void LJI(IMUser iMUser, String str, BaseContent baseContent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(baseContent);
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(TextContent.obtain(str));
        }
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(C1717280ugF.LIZLLL(iMUser.getUid()));
        if (baseContent instanceof TextContent) {
            c1743650vMmLIZIZ.LIZ.LJIIJJI = ((TextContent) baseContent).getReferenceInfo();
        }
        c1743650vMmLIZIZ.LIZJ(iMUser.getUid());
        c1743650vMmLIZIZ.LIZ.LIZJ = arrayList;
        c1743650vMmLIZIZ.LJII();
    }

    public static boolean LJ(List list, String str, SharePackage sharePackage, BaseContent baseContent) {
        return LJFF(list, str, sharePackage, baseContent, null, null);
    }

    public static void LJII(final Context context, final List<IMContact> list, final SharePackage sharePackage, final BaseContent baseContent, final Callback<Boolean> callback) {
        if (sharePackage == null) {
            return;
        }
        String string = sharePackage.getExtras().getString("msg");
        IMContact[] iMContactArr = (IMContact[]) list.toArray(new IMContact[0]);
        InterfaceC579580MhV interfaceC579580MhV = new InterfaceC579580MhV() { // from class: X.0y1X
            @Override // X.InterfaceC579580MhV
            public final void LIZ(final String str) {
                Context context2 = context;
                final List list2 = list;
                final SharePackage sharePackage2 = sharePackage;
                final BaseContent baseContent2 = baseContent;
                final Callback callback2 = callback;
                new C2348771Gq8(context2, new InterfaceC2348781Gq9() { // from class: X.0y1Y
                    @Override // X.InterfaceC2348781Gq9
                    public final void sendMsg() {
                        List list3 = list2;
                        String str2 = str;
                        SharePackage sharePackage3 = sharePackage2;
                        BaseContent baseContent3 = baseContent2;
                        Callback callback3 = callback2;
                        C1845760y1T.LJ(list3, str2, sharePackage3, baseContent3);
                        if (callback3 != null) {
                            callback3.run(Boolean.TRUE);
                        }
                    }
                }).sendMsg();
            }
        };
        InterfaceC579580MhV interfaceC579580MhV2 = new InterfaceC579580MhV() { // from class: X.0y1Z
            @Override // X.InterfaceC579580MhV
            public final void LIZ(String str) {
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.run(Boolean.FALSE);
                }
            }
        };
        C1845780y1V c1845780y1V = new C1845780y1V(context);
        c1845780y1V.LIZIZ = iMContactArr;
        ACListenerS43S0100000_6 aCListenerS43S0100000_6 = null;
        c1845780y1V.LIZJ = null;
        c1845780y1V.LIZLLL = sharePackage;
        c1845780y1V.LJ = interfaceC579580MhV2;
        c1845780y1V.LJFF = interfaceC579580MhV;
        C1102804Cx.LIZIZ(context, 416);
        C1102804Cx.LIZIZ(context, 335);
        if (string == null) {
            string = "";
        }
        c1845780y1V.LJI = string;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ImShareDialog(c1845780y1V, aCListenerS43S0100000_6));
    }

    public static Observable LIZJ(final Callback callback, final ITipParams iTipParams, final String str, final List list, final List list2, final boolean z) {
        return Observable.fromIterable(list2).subscribeOn(ImThreadManager.LIZLLL()).flatMap(new Function() { // from class: X.0y1U
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                final boolean z2;
                String str2;
                Callback callback2 = callback;
                List list3 = list2;
                boolean z3 = z;
                final List<IMContact> list4 = list;
                final String str3 = str;
                final ITipParams iTipParams2 = iTipParams;
                final SharePackage sharePackage = (SharePackage) obj;
                final String string = UUID.randomUUID().toString();
                if (callback2 != null) {
                    callback2.run(string);
                }
                if (list3.indexOf(sharePackage) == list3.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z3) {
                    C580120MiN.LIZIZ(sharePackage, string, list4);
                    for (IMContact iMContact : list4) {
                        new C1854550yFe();
                        C1854550yFe.LLILZ(sharePackage, iMContact, false, false, "chat");
                    }
                    if (z2) {
                        str2 = str3;
                    } else {
                        str2 = "";
                    }
                    LegacyLoggerKt.LJII(sharePackage, str2, list4);
                }
                return Observable.create(new ObservableOnSubscribe(list4, z2, str3, sharePackage, string, iTipParams2) { // from class: X.0y1W
                    public final /* synthetic */ List LIZ;
                    public final /* synthetic */ boolean LIZIZ;
                    public final /* synthetic */ String LIZJ;
                    public final /* synthetic */ SharePackage LIZLLL;
                    public final /* synthetic */ ITipParams LJ;

                    {
                        this.LJ = iTipParams2;
                    }

                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(final ObservableEmitter observableEmitter) {
                        List list5 = this.LIZ;
                        boolean z4 = this.LIZIZ;
                        String str4 = this.LIZJ;
                        SharePackage sharePackage2 = this.LIZLLL;
                        ITipParams iTipParams3 = this.LJ;
                        if (!z4) {
                            str4 = "";
                        }
                        C1845760y1T.LJFF(list5, str4, sharePackage2, null, new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.im.sdk.share.helper.ShareHelper$5
                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onShareComplete(SharePackage sharePackage3, List<? extends IMContact> list6) {
                                observableEmitter.onNext(Boolean.TRUE);
                                observableEmitter.onComplete();
                            }
                        }, iTipParams3);
                    }
                }).onErrorReturn(new Function() { // from class: X.0y1a
                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj2) {
                        return Boolean.TRUE;
                    }
                });
            }
        }).observeOn(AndroidSchedulers.mainThread());
    }

    public static boolean LJFF(List list, String str, SharePackage sharePackage, BaseContent baseContent, IImShareCallback iImShareCallback, ITipParams iTipParams) {
        boolean z;
        String str2;
        if (sharePackage == null) {
            C559630LqQ.LIZIZ("sharepackage can not be null");
            if (iImShareCallback != null) {
                iImShareCallback.onShareFailedWithUser(sharePackage, list, null);
            }
            return false;
        }
        ArrayList arrayList = new ArrayList();
        sharePackage.getExtras().putString("extra_send_text", str);
        if (list == null || ((list instanceof Collection) && list.isEmpty())) {
            z = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IMContact iMContact = (IMContact) it.next();
                if (iMContact != null && Intrinsics.areEqual(C1846160y27.LIZ(iMContact).LIZIZ(), Boolean.TRUE)) {
                    z = true;
                    sharePackage.getExtras().putBoolean("incentive_chat_snackbar_progress_entry", true);
                    break;
                }
            }
            z = false;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if (sharePackage.getExtras().getBoolean("share_full_screen")) {
            topActivity = ActivityStack.getPreviousActivity();
        }
        if (topActivity != null) {
            if (z) {
                if (iTipParams != null) {
                    iTipParams.LIZIZ(Integer.valueOf(TipShowMoment.SEND_AFTER.getValue()));
                }
                arrayList.add(new ShareTipsCallBack(topActivity, C1845850y1c.LIZIZ(topActivity, sharePackage, iTipParams)));
            } else {
                arrayList.add(new ShareTipsCallBack(topActivity, iTipParams));
            }
        }
        if (iImShareCallback != null) {
            arrayList.add(iImShareCallback);
        }
        C1847680y4Z c1847680y4Z = C1847680y4Z.LIZIZ;
        IImShareCallback iImShareCallbackLJIIJ = c1847680y4Z.LJIIJ();
        if (iImShareCallback != null) {
            arrayList.add(iImShareCallbackLJIIJ);
        }
        HashMap map = new HashMap();
        if (list != null) {
            map.put("chat_cnt", Integer.toString(list.size()));
        }
        ShareStateRecordCache shareStateRecordCache = C1853680yEF.LIZ;
        if (baseContent != null) {
            C1841940xvJ.LIZJ(sharePackage, baseContent);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str) && ((str2 = (String) sharePackage.getExtras().get("msg")) == null || str2.length() == 0)) {
            sharePackage.getExtras().putString("msg", str);
        }
        C1853680yEF.LIZIZ(sharePackage, list, arrayList, map, c1847680y4Z.LJI());
        if (iImShareCallback != null) {
            iImShareCallback.onShareComplete(sharePackage, list);
        }
        return true;
    }
}
