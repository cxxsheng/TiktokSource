package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImSelfAvatarOptimizeIsVaild;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImTopWindowHidehostAvatarExp;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yAZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851400yAZ {
    public static boolean LIZIZ() {
        if (C1851490yAi.LIZ(32) && !UserActiveStatusManager.LJIJJ()) {
            return true;
        }
        return false;
    }

    public static AbstractC1851800yBD LIZ(int i) {
        if (i == TopWindowType.PastMemory.getType()) {
            return PlatformAbility.LIZIZ.getMemories().LIZ();
        }
        if (i == TopWindowType.SchoolInfo.getType()) {
            return new AbstractC1851800yBD() { // from class: X.0yAT
                @Override // X.AbstractC1851800yBD
                public final Integer LJFF() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIIZZ(int i2, String str) {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIZ() {
                    return "school_daily";
                }

                @Override // X.AbstractC1851800yBD
                public final Integer LJIIJ() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIIL() {
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILIIL(C1851420yAb params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final int LJII() {
                    return TopWindowType.SchoolInfo.getType();
                }

                static {
                    if (PlatformAbility.LIZIZ.getSchool().LIZLLL() && !C1851400yAZ.LIZIZ()) {
                        C1851480yAh.LIZ();
                    }
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILJJIL() {
                    if (PlatformAbility.LIZIZ.getSchool().LIZLLL() && !C1851400yAZ.LIZIZ() && !C1851480yAh.LIZ()) {
                        return true;
                    }
                    return false;
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
                @Override // X.AbstractC1851800yBD
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZLLL(X.C1389070m8s r5) {
                    /*
                        r4 = this;
                        java.lang.String r0 = "params"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        java.lang.String r1 = "aweme://skylight/enter_school_story"
                        java.lang.String r0 = "top_window"
                        X.16ET r3 = X.C1726060uuP.LIZ(r1, r0)
                        java.lang.String r0 = "smart_router"
                        r3.LJFF = r0
                        java.util.Map<java.lang.String, java.lang.String> r0 = r5.LIZLLL
                        java.lang.String r2 = "school_id"
                        if (r0 == 0) goto L44
                        java.lang.Object r1 = r0.get(r2)
                        java.lang.String r1 = (java.lang.String) r1
                    L1d:
                        android.content.Intent r0 = r3.LIZJ
                        r0.putExtra(r2, r1)
                        java.util.Map<java.lang.String, java.lang.String> r0 = r5.LIZLLL
                        java.lang.String r2 = "has_updated"
                        if (r0 == 0) goto L42
                        java.lang.Object r1 = r0.get(r2)
                        java.lang.String r1 = (java.lang.String) r1
                        if (r1 == 0) goto L42
                        java.lang.String r0 = "true"
                        boolean r0 = r1.equals(r0)
                        r1 = 1
                        if (r0 != r1) goto L42
                    L39:
                        android.content.Intent r0 = r3.LIZJ
                        r0.putExtra(r2, r1)
                        r3.LIZIZ()
                        return
                    L42:
                        r1 = 0
                        goto L39
                    L44:
                        r1 = 0
                        goto L1d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1851340yAT.LIZLLL(X.0m8s):void");
                }
            };
        }
        if (i == TopWindowType.CloseFriend.getType()) {
            return new AbstractC1851800yBD() { // from class: X.0yAW
                public static final /* synthetic */ int LIZJ = 0;

                @Override // X.AbstractC1851800yBD
                public final String LJIIIIZZ(int i2, String str) {
                    if (i2 == 1) {
                        return "aweme://skylight/disable_close_friends_guide";
                    }
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIZ() {
                    return "close_friend_guide";
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIIL() {
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final Integer LJFF() {
                    return Integer.valueOf(R.drawable.im_skylight_close_friends_guid);
                }

                @Override // X.AbstractC1851800yBD
                public final int LJII() {
                    return TopWindowType.CloseFriend.getType();
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILJJIL() {
                    return C1851480yAh.LIZ();
                }

                @Override // X.AbstractC1851800yBD
                public final Integer LJIIJ() {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    boolean zLJJL = platformAbility.getMoment().LJJL();
                    Integer numValueOf = Integer.valueOf(R.drawable.im_bg_close_friends_moment_red_add);
                    Integer numValueOf2 = Integer.valueOf(R.drawable.im_bg_close_friends_moment_dot);
                    if (zLJJL) {
                        if (!platformAbility.getMoment().LJIILL()) {
                            return numValueOf2;
                        }
                        return numValueOf;
                    }
                    if (platformAbility.getMoment().LJJLI()) {
                        return numValueOf;
                    }
                    return numValueOf2;
                }

                @Override // X.AbstractC1851800yBD
                public final void LIZLLL(C1389070m8s params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (PlatformAbility.LIZIZ.getMoment().LJJJJZ(params.LJ, params.LIZ)) {
                        return;
                    }
                    C16ET c16etLIZ = C1726060uuP.LIZ(params.LIZJ, "top_window");
                    c16etLIZ.LJFF = "smart_router";
                    c16etLIZ.LIZIZ();
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILIIL(C1851420yAb params) {
                    Map<String, String> mapLJIIJ;
                    String str;
                    String str2;
                    Intrinsics.checkNotNullParameter(params, "params");
                    CircleImageView circleImageView = params.LIZ;
                    RemoteImageView remoteImageView = params.LIZIZ;
                    boolean z = params.LJFF;
                    IconInfo iconInfo = params.LJI;
                    Context context = params.LIZLLL;
                    if (!z || !ABImTopWindowHidehostAvatarExp.LIZJ || iconInfo == null || (mapLJIIJ = iconInfo.LJIIJ()) == null || (str = mapLJIIJ.get("self_avatar")) == null) {
                        return false;
                    }
                    Map<String, String> mapLJIIJ2 = iconInfo.LJIIJ();
                    if (mapLJIIJ2 != null && (str2 = mapLJIIJ2.get("self_avatar_type")) != null && Integer.parseInt(str2) == 0) {
                        if (circleImageView != null) {
                            circleImageView.p = true;
                        }
                        UrlModel urlModel = new UrlModel();
                        urlModel.setUrlList(new ArrayList());
                        List<String> urlList = urlModel.getUrlList();
                        if (urlList != null) {
                            urlList.add(str);
                        }
                        C0MOY.LIZJ(circleImageView, urlModel, 0, 0, false);
                        if (remoteImageView != null) {
                            C1707880uR5.LIZLLL(remoteImageView);
                        }
                        if (circleImageView != null) {
                            C1707880uR5.LJFF(circleImageView);
                        }
                        return true;
                    }
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(0);
                    }
                    if (circleImageView != null) {
                        circleImageView.setVisibility(8);
                    }
                    C1851220yAH.LIZ.getClass();
                    C1851220yAH.LJ(remoteImageView, str, context);
                    return true;
                }
            };
        }
        if (i == TopWindowType.PromoteInfo.getType()) {
            return new AbstractC1851800yBD() { // from class: X.0m9o
                @Override // X.AbstractC1851800yBD
                public final Integer LJFF() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIIZZ(int i2, String str) {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIZ() {
                    return "new_event";
                }

                @Override // X.AbstractC1851800yBD
                public final Integer LJIIJ() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIIL() {
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILIIL(C1851420yAb params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILJJIL() {
                    return true;
                }

                @Override // X.AbstractC1851800yBD
                public final int LJII() {
                    return TopWindowType.PromoteInfo.getType();
                }

                @Override // X.AbstractC1851800yBD
                public final void LIZLLL(C1389070m8s params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    C16ET c16etLIZ = C1726060uuP.LIZ(params.LIZJ, "top_window");
                    c16etLIZ.LJFF = "smart_router";
                    c16etLIZ.LIZIZ();
                }
            };
        }
        if (i == TopWindowType.UserVirtual.getType()) {
            return new AbstractC1851800yBD() { // from class: X.0yAS
                @Override // X.AbstractC1851800yBD
                public final Integer LJFF() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIIZZ(int i2, String str) {
                    if (i2 == 1) {
                        return "aweme://skylight/disable_virtural_guide";
                    }
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIZ() {
                    return "avatar_guide";
                }

                @Override // X.AbstractC1851800yBD
                public final Integer LJIIJ() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIIL() {
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final int LJII() {
                    return TopWindowType.UserVirtual.getType();
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILJJIL() {
                    if (PlatformAbility.LIZIZ.getProfile().LIZ()) {
                        boolean z = C1848000y55.LIZ;
                        if (C1848000y55.LIZ && C1848000y55.LIZIZ) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final void LIZLLL(C1389070m8s params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    platformAbility.getInteraction().LIZ(params.LIZIZ, "message", "online_board_guide", "im_emoji", platformAbility.getAccount().getCurUser(), false);
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILIIL(C1851420yAb params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    CircleImageView circleImageView = params.LIZ;
                    RemoteImageView remoteImageView = params.LIZIZ;
                    String str = params.LIZJ;
                    Context context = params.LIZLLL;
                    if (circleImageView != null) {
                        circleImageView.setVisibility(8);
                    }
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(0);
                    }
                    if (str != null && !TextUtils.isEmpty(str)) {
                        if (remoteImageView != null) {
                            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
                            c555440Ljf.LIZ.LIZLLL = str;
                            c555440Ljf.LIZ("cause_UserVirtualIconType");
                            c555440Ljf.LIZ.setAutoPlayAnimations(true);
                            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(context, R.drawable.im_legacy_profile_loading);
                            c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                        }
                    } else if (remoteImageView != null) {
                        remoteImageView.setActualImageResource(R.drawable.im_legacy_profile_loading);
                        return true;
                    }
                    return true;
                }
            };
        }
        if (i == TopWindowType.TogetherWatchLive.getType()) {
            return new AbstractC1851800yBD() { // from class: X.0yAc
                @Override // X.AbstractC1851800yBD
                public final Integer LJFF() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIIZZ(int i2, String str) {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIZ() {
                    return "co_play_watch";
                }

                @Override // X.AbstractC1851800yBD
                public final Integer LJIIJ() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIIL() {
                    return true;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILIIL(C1851420yAb params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILJJIL() {
                    return true;
                }

                @Override // X.AbstractC1851800yBD
                public final int LJII() {
                    return TopWindowType.TogetherWatchLive.getType();
                }

                @Override // X.AbstractC1851800yBD
                public final void LIZLLL(C1389070m8s params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    C16ET c16etLIZ = C1726060uuP.LIZ(params.LIZJ, "top_window");
                    c16etLIZ.LJFF = "smart_router";
                    c16etLIZ.LIZIZ();
                }
            };
        }
        if (i == TopWindowType.InterestGroup.getType()) {
            return new AbstractC1851800yBD() { // from class: X.0m8q
                @Override // X.AbstractC1851800yBD
                public final Integer LJFF() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIIZZ(int i2, String str) {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIZ() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final Integer LJIIJ() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIIL() {
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILIIL(C1851420yAb params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILJJIL() {
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final int LJII() {
                    return TopWindowType.InterestGroup.getType();
                }

                @Override // X.AbstractC1851800yBD
                public final void LIZLLL(C1389070m8s params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    C16ET c16etLIZ = C1726060uuP.LIZ(params.LIZJ, "top_window");
                    c16etLIZ.LJFF = "smart_router";
                    c16etLIZ.LIZIZ();
                }
            };
        }
        if (i == TopWindowType.TogetherWatchBigRoom.getType()) {
            return new C1851410yAa();
        }
        if (i == TopWindowType.CloneXSquare.getType()) {
            return new AbstractC1851800yBD() { // from class: X.0yAY
                @Override // X.AbstractC1851800yBD
                public final Integer LJFF() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIIZZ(int i2, String str) {
                    if (i2 == 1) {
                        return "aweme://skylight/disable_virtural_guide";
                    }
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIZ() {
                    return "avatar_square";
                }

                @Override // X.AbstractC1851800yBD
                public final Integer LJIIJ() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIIL() {
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILJJIL() {
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final int LJII() {
                    return TopWindowType.CloneXSquare.getType();
                }

                @Override // X.AbstractC1851800yBD
                public final void LIZLLL(C1389070m8s params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    C16ET c16etLIZ = C1726060uuP.LIZ(params.LIZJ, "top_window");
                    c16etLIZ.LJFF = "smart_router";
                    c16etLIZ.LIZIZ();
                }

                /* JADX WARN: Removed duplicated region for block: B:27:0x0096  */
                @Override // X.AbstractC1851800yBD
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LJIILIIL(X.C1851420yAb r10) {
                    /*
                        r9 = this;
                        java.lang.String r0 = "params"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        com.ss.android.ugc.aweme.base.ui.CircleImageView r3 = r10.LIZ
                        com.ss.android.ugc.aweme.base.ui.RemoteImageView r4 = r10.LIZIZ
                        java.lang.String r8 = r10.LIZJ
                        android.content.Context r7 = r10.LIZLLL
                        com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo r5 = r10.LJI
                        com.ss.android.ugc.aweme.profile.model.User r0 = X.C0FQE.LIZIZ()
                        int r1 = r0.getGender()
                        r2 = 1
                        if (r1 == r2) goto L85
                        r0 = 2
                        if (r1 != r0) goto L96
                        if (r5 == 0) goto L96
                        java.util.Map r1 = r5.LJIIJ()
                        if (r1 == 0) goto L96
                        java.lang.String r0 = "female"
                        java.lang.Object r0 = r1.get(r0)
                        java.lang.String r0 = (java.lang.String) r0
                    L2d:
                        r5 = 0
                        if (r0 == 0) goto L37
                        int r1 = r0.length()
                        if (r1 == 0) goto L37
                        r8 = r0
                    L37:
                        if (r8 == 0) goto L98
                        boolean r0 = android.text.TextUtils.isEmpty(r8)
                        if (r0 != 0) goto L98
                        if (r4 == 0) goto L98
                        X.0Ljf r6 = new X.0Ljf
                        r6.<init>(r4)
                        com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r6.LIZ
                        r0.LIZLLL = r8
                        r0.setAutoPlayAnimations(r2)
                        java.lang.String r0 = "cause_CloneXSquareIconType"
                        r6.LIZ(r0)
                        android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
                        com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r6.LIZ
                        r0.setConfig(r1)
                        r0 = 2131246564(0x7f083de4, float:1.8109636E38)
                        android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r7, r0)
                        com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r6.LIZ
                        r0.LJJIIZ = r1
                        com.ss.android.ugc.aweme.im.internal.IAccessService r0 = X.C1754270vdu.LIZ()
                        com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getProxy()
                        boolean r1 = r0.userFrescoImPrivateCache()
                        com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r6.LIZ
                        r0.setUsePrivate(r1)
                        com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r6.LIZ
                        com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.loadFresco(r0)
                        r4.setVisibility(r5)
                        if (r3 == 0) goto L84
                        r0 = 8
                        r3.setVisibility(r0)
                    L84:
                        return r2
                    L85:
                        if (r5 == 0) goto L96
                        java.util.Map r1 = r5.LJIIJ()
                        if (r1 == 0) goto L96
                        java.lang.String r0 = "male"
                        java.lang.Object r0 = r1.get(r0)
                        java.lang.String r0 = (java.lang.String) r0
                        goto L2d
                    L96:
                        r0 = 0
                        goto L2d
                    L98:
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1851390yAY.LJIILIIL(X.0yAb):boolean");
                }
            };
        }
        if (i == TopWindowType.SelfInvisibleAvatar.getType()) {
            return new AbstractC1851800yBD() { // from class: X.0yAV
                @Override // X.AbstractC1851800yBD
                public final Integer LJFF() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIZ() {
                    return "invisible";
                }

                @Override // X.AbstractC1851800yBD
                public final Integer LJIIJ() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIIL() {
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final int LJII() {
                    return TopWindowType.SelfInvisibleAvatar.getType();
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILJJIL() {
                    ABImSelfAvatarOptimizeIsVaild.LIZ.getClass();
                    if (!ABImSelfAvatarOptimizeIsVaild.LIZJ || !C1851490yAi.LIZ(32) || UserActiveStatusManager.LJIJJ()) {
                        return false;
                    }
                    return true;
                }

                @Override // X.AbstractC1851800yBD
                public final void LIZLLL(C1389070m8s params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    C16ET c16etLIZ = C1726060uuP.LIZ(params.LIZJ, "top_window");
                    c16etLIZ.LJFF = "smart_router";
                    c16etLIZ.LIZIZ();
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1851800yBD
                public final boolean LJIILIIL(C1851420yAb params) {
                    Map<String, String> mapLJIIJ;
                    String str;
                    String str2;
                    List<String> urlList;
                    Intrinsics.checkNotNullParameter(params, "params");
                    CircleImageView circleImageView = params.LIZ;
                    RemoteImageView remoteImageView = params.LIZIZ;
                    Context context = params.LIZLLL;
                    IconInfo iconInfo = params.LJI;
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (!platformAbility.getProfile().LJJJI()) {
                        UrlModel avatarThumb = platformAbility.getAccount().getCurUser().getAvatarThumb();
                        Object objFirst = null;
                        if (avatarThumb != null) {
                            urlList = avatarThumb.getUrlList();
                        } else {
                            urlList = null;
                        }
                        List listLIZ = C0G0D.LIZ(urlList);
                        if (C1748690vUu.LIZIZ(listLIZ)) {
                            objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) listLIZ);
                        }
                        if (circleImageView != null) {
                            circleImageView.p = true;
                        }
                        UrlModel urlModel = new UrlModel();
                        urlModel.setUrlList(new ArrayList());
                        List<String> urlList2 = urlModel.getUrlList();
                        if (urlList2 != 0) {
                            urlList2.add(objFirst);
                        }
                        C0MOY.LIZJ(circleImageView, urlModel, 0, 0, false);
                        if (remoteImageView != null) {
                            C1707880uR5.LIZLLL(remoteImageView);
                        }
                        if (circleImageView != null) {
                            C1707880uR5.LJFF(circleImageView);
                        }
                        return true;
                    }
                    if (iconInfo == null || (mapLJIIJ = iconInfo.LJIIJ()) == null || (str = mapLJIIJ.get("self_avatar")) == null) {
                        return false;
                    }
                    Map<String, String> mapLJIIJ2 = iconInfo.LJIIJ();
                    if (mapLJIIJ2 != null && (str2 = mapLJIIJ2.get("self_avatar_type")) != null && Integer.parseInt(str2) == 0) {
                        if (circleImageView != null) {
                            circleImageView.p = true;
                        }
                        UrlModel urlModel2 = new UrlModel();
                        urlModel2.setUrlList(new ArrayList());
                        List<String> urlList3 = urlModel2.getUrlList();
                        if (urlList3 != null) {
                            urlList3.add(str);
                        }
                        C0MOY.LIZJ(circleImageView, urlModel2, 0, 0, false);
                        if (remoteImageView != null) {
                            C1707880uR5.LIZLLL(remoteImageView);
                        }
                        if (circleImageView != null) {
                            C1707880uR5.LJFF(circleImageView);
                        }
                        return true;
                    }
                    if (remoteImageView == null) {
                        return false;
                    }
                    C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
                    FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                    frescoLoadParams.LIZLLL = str;
                    frescoLoadParams.setAutoPlayAnimations(true);
                    c555440Ljf.LIZ("cause_SelfInvisiableAvatarIconType");
                    c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                    c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                    c555440Ljf.LIZ.LJJIIJ = ContextCompat.getDrawable(context, R.drawable.im_legacy_profile_loading);
                    c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(context, R.drawable.im_legacy_profile_loading);
                    c555440Ljf.LIZ.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0ylY
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                            getClass();
                            if (animatable != null) {
                                try {
                                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                                    animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
                                    ((AnimatedDrawable2) animatable).start();
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.vie.con26.SelfInvisiableAvatarIconType", "setupAnimation", "java/lang/Throwable", ProfileManager.VERSION);
                                    IMLog.LIZLLL("bindCloneXAnimAvatar", "onFinalImageSet error ", th);
                                }
                            }
                        }
                    });
                    ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                    remoteImageView.setVisibility(0);
                    if (circleImageView != null) {
                        circleImageView.setVisibility(8);
                    }
                    return true;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIIZZ(int i2, String str) {
                    if (i2 == 2) {
                        String strLIZ = C0FQE.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(strLIZ);
                        return StringBuilderCache.release(sb);
                    }
                    return null;
                }
            };
        }
        if (i == TopWindowType.CloneXSelf.getType()) {
            return new AbstractC1851800yBD() { // from class: X.0yAX
                @Override // X.AbstractC1851800yBD
                public final Integer LJFF() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIIZZ(int i2, String str) {
                    if (i2 == 1) {
                        return "aweme://skylight/disable_virtural_guide";
                    }
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIZ() {
                    return "avatar";
                }

                @Override // X.AbstractC1851800yBD
                public final Integer LJIIJ() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIIL() {
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILJJIL() {
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final int LJII() {
                    return TopWindowType.CloneXSelf.getType();
                }

                @Override // X.AbstractC1851800yBD
                public final void LIZLLL(C1389070m8s params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    C16ET c16etLIZ = C1726060uuP.LIZ(params.LIZJ, "top_window");
                    c16etLIZ.LJFF = "smart_router";
                    c16etLIZ.LIZIZ();
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILIIL(C1851420yAb params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    CircleImageView circleImageView = params.LIZ;
                    RemoteImageView remoteImageView = params.LIZIZ;
                    String str = params.LIZJ;
                    Context context = params.LIZLLL;
                    if (str == null || str.length() == 0 || remoteImageView == null) {
                        return false;
                    }
                    C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
                    FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                    frescoLoadParams.LIZLLL = str;
                    frescoLoadParams.setAutoPlayAnimations(true);
                    c555440Ljf.LIZ("cause_CloneXSelfIconType");
                    c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                    c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                    c555440Ljf.LIZ.LJJIIJ = ContextCompat.getDrawable(context, R.drawable.im_legacy_profile_loading);
                    c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(context, R.drawable.im_legacy_profile_loading);
                    c555440Ljf.LIZ.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0ylX
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                            getClass();
                            if (animatable != null) {
                                try {
                                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                                    animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
                                    ((AnimatedDrawable2) animatable).start();
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.vie.con26.CloneXSelfIconType", "setupAnimation", "java/lang/Throwable", ProfileManager.VERSION);
                                    IMLog.LIZLLL("bindCloneXAnimAvatar", "onFinalImageSet error ", th);
                                }
                            }
                        }
                    });
                    ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                    remoteImageView.setVisibility(0);
                    if (circleImageView != null) {
                        circleImageView.setVisibility(8);
                    }
                    return true;
                }
            };
        }
        if (i == TopWindowType.NearbyGroup.getType()) {
            return new AbstractC1851800yBD() { // from class: X.0m8r
                @Override // X.AbstractC1851800yBD
                public final Integer LJFF() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIIZZ(int i2, String str) {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final String LJIIIZ() {
                    return "nearby_group";
                }

                @Override // X.AbstractC1851800yBD
                public final Integer LJIIJ() {
                    return null;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIIL() {
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILIIL(C1851420yAb params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final boolean LJIILJJIL() {
                    return false;
                }

                @Override // X.AbstractC1851800yBD
                public final int LJII() {
                    return TopWindowType.NearbyGroup.getType();
                }

                @Override // X.AbstractC1851800yBD
                public final void LIZLLL(C1389070m8s params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    C16ET c16etLIZ = C1726060uuP.LIZ(params.LIZJ, "top_window");
                    c16etLIZ.LJFF = "smart_router";
                    c16etLIZ.LIZIZ();
                }
            };
        }
        return new AbstractC1851800yBD() { // from class: X.0m8p
            @Override // X.AbstractC1851800yBD
            public final Integer LJFF() {
                return null;
            }

            @Override // X.AbstractC1851800yBD
            public final String LJIIIIZZ(int i2, String str) {
                return str;
            }

            @Override // X.AbstractC1851800yBD
            public final String LJIIIZ() {
                return null;
            }

            @Override // X.AbstractC1851800yBD
            public final Integer LJIIJ() {
                return null;
            }

            @Override // X.AbstractC1851800yBD
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.AbstractC1851800yBD
            public final boolean LJIILIIL(C1851420yAb params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return false;
            }

            @Override // X.AbstractC1851800yBD
            public final boolean LJIILJJIL() {
                return true;
            }

            @Override // X.AbstractC1851800yBD
            public final int LJII() {
                return TopWindowType.DEFAULT.getType();
            }

            @Override // X.AbstractC1851800yBD
            public final void LIZLLL(C1389070m8s params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C16ET c16etLIZ = C1726060uuP.LIZ(params.LIZJ, "top_window");
                c16etLIZ.LJFF = "smart_router";
                c16etLIZ.LIZIZ();
            }
        };
    }
}
