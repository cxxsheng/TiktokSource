package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954970aqi extends AbstractC954790aqQ implements C0BJ7 {
    public static final int LJI = UtilityKotlinExtentionsKt.LJIIJ(108);
    public static final int LJII = UtilityKotlinExtentionsKt.LJIIJ(38);
    public final InterfaceC954850aqW LIZIZ;
    public View LIZJ;
    public ViewGroup LIZLLL;
    public C954980aqj LJ;
    public Context LJFF;

    @Override // X.C0BJ7
    public final void LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // X.C0BJ7
    public final void LJI(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.MultiLinkPermanentRoom.INSTANCE;
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LIZJ() {
        C954980aqj c954980aqj = this.LJ;
        if (c954980aqj != null) {
            c954980aqj.release();
        }
        this.LJ = null;
        ViewGroup viewGroup = this.LIZLLL;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
    }

    public C954970aqi(C954840aqV profileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        this.LIZIZ = profileContext;
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C955080aqt c955080aqt = (C955080aqt) interfaceC954800aqR;
        Context context = c955080aqt.getContext();
        if (context != null) {
            this.LJFF = context;
            View viewLIZIZ = c955080aqt.LIZIZ(R.layout.__res_0x7f0d4058, true);
            ViewGroup viewGroup = null;
            if (viewLIZIZ != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.s_s_res_0x7f0a7ea3);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.qat);
            }
            this.LIZLLL = viewGroup;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0aqj] */
    @Override // X.InterfaceC955240ar9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.android.live.base.model.user.NewProfileUser r9) {
        /*
            r8 = this;
            java.lang.String r0 = "user"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            android.content.Context r5 = r8.LJFF
            if (r5 == 0) goto L8d
            X.0ZMs r0 = new com.bytedance.android.livesdk.config.SSettingKey<java.lang.String>() { // from class: X.0ZMs
                static {
                    /*
                        X.0ZMs r0 = new X.0ZMs
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0ZMs) X.0ZMs.LIZ X.0ZMs
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C902710ZMs.<clinit>():void");
                }

                {
                    /*
                        r6 = this;
                        java.lang.String r1 = "live_profile_resident_guest_lynx_scheme"
                        java.lang.String r2 = "资料卡常驻嘉宾/聊天室scheme链接"
                        java.lang.String r3 = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/chatroom_lynx_douyin/pages/profile_permanent_guest_view/template.js"
                        java.lang.String r4 = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/chatroom_lynx_douyin/pages/profile_permanent_guest_view/template.js"
                        r5 = 0
                        r0 = r6
                        r0.<init>(r1, r2, r3, r4, r5)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C902710ZMs.<init>():void");
                }
            }
            java.lang.Object r4 = r0.getValue()
            java.lang.String r4 = (java.lang.String) r4
            X.0aqj r0 = r8.LJ
            if (r0 == 0) goto L18
            r0.release()
        L18:
            r7 = 0
            r8.LJ = r7
            android.view.ViewGroup r0 = r8.LIZLLL
            if (r0 == 0) goto L22
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
        L22:
            com.bytedance.android.live.base.model.user.ProfileOpenArea r0 = r9.openArea
            if (r0 == 0) goto L97
            com.bytedance.android.live.base.model.user.ProfileBusinessArea r0 = r0.businessAreaV3
            if (r0 == 0) goto L97
            com.bytedance.android.live.base.model.user.ResidentGuestBanner r3 = r0.residentGuestBanner
            if (r3 == 0) goto L98
            java.util.List<? extends com.bytedance.android.live.base.model.user.IBaseUser> r0 = r3.c
        L30:
            r6 = 0
            r2 = 1
            if (r0 == 0) goto L95
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L95
            r0 = 0
        L3b:
            r1 = r0 ^ 1
            if (r3 == 0) goto L93
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r3.d
            if (r0 == 0) goto L93
        L43:
            com.google.gson.Gson r0 = com.bytedance.android.live.GsonHelper.get()
            java.lang.String r3 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r3)
            if (r1 == 0) goto L8e
            int r6 = X.C954970aqi.LJI
        L4f:
            android.view.ViewGroup r1 = r8.LIZLLL
            if (r1 == 0) goto L5f
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            if (r0 == 0) goto L5c
            r0.height = r6
            r7 = r0
        L5c:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r1, r7)
        L5f:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            android.net.Uri r2 = com.bytedance.android.annie.api.AnnieHelper.createLynxSchemeByUrl(r4)
            int r1 = X.C1621630sBy.LJJI()
            X.0aqj r0 = new X.0aqj
            r0.<init>(r5, r2, r1)
            r8.LJ = r0
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.String r0 = "resident_guest_data"
            r2.put(r0, r3)
            com.bytedance.android.live.base.model.user.BaseProfileInfo r0 = r9.baseProfileInfo
            java.lang.String r1 = r0.getIdStr()
            java.lang.String r0 = "target_user_id"
            r2.put(r0, r1)
            X.0aqj r0 = r8.LJ
            if (r0 == 0) goto L8d
            r0.LIZJ(r4, r2)
        L8d:
            return
        L8e:
            if (r2 == 0) goto L4f
            int r6 = X.C954970aqi.LJII
            goto L4f
        L93:
            r2 = 0
            goto L43
        L95:
            r0 = 1
            goto L3b
        L97:
            r3 = r7
        L98:
            r0 = r7
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C954970aqi.LIZLLL(com.bytedance.android.live.base.model.user.NewProfileUser):void");
    }
}
