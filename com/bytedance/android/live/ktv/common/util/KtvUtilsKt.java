package com.bytedance.android.live.ktv.common.util;

import X.C0AJY;
import X.C1621630sBy;
import X.C268450AXg;
import X.C309360Bxj;
import X.C442650HHg;
import X.C648630PPm;
import X.C649390PSk;
import X.C649420PSn;
import X.C652210PbM;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702306eo;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livehostapi.foundation.depend.HostLargeFontParam;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvUtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS312S0000000_15.get$arr$(72));

    public static final boolean LJJIJIL(int i, int i2) {
        return i == 9 && i2 == 0;
    }

    public static final Set<Long> LJII() {
        return (Set) LIZ.getValue();
    }

    public static final boolean LJJ() {
        LiveMode value;
        InterfaceC1702306eo<LiveMode> liveMode;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (liveMode = interfaceC1591810rPsLJIIJ.getLiveMode()) != null) {
            value = liveMode.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.SCREEN_RECORD) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIIZ() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IUserAttr userUserAttr;
        List<Integer> adminPrivileges;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && iMiddlewareUserCenterUser.isAdmin() && (userUserAttr = iMiddlewareUserCenterUser.getUserUserAttr()) != null && (adminPrivileges = userUserAttr.getAdminPrivileges()) != null) {
            LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
            LiveRoomPermission liveRoomPermission2 = LiveRoomPermission.LJII;
            if (adminPrivileges.contains(7)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final float LIZLLL(float f) {
        return (f * C652210PbM.LIZ) + 0.5f;
    }

    public static int LJFF(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C442650HHg.LIZ().getResources(), i);
    }

    public static final boolean LJIILLIIL(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        return LJIIJJI(musicPanel.getAccompanimentTrackLocalPath());
    }

    public static final boolean LJIJ(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        return LJIIJJI(musicPanel.getFullTrackLocalPath());
    }

    public static final boolean LJJII(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        return !TextUtils.isEmpty(musicPanel.getAccompanimentTrackLocalPath());
    }

    public static final boolean LJJIIJZLJL(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        return !TextUtils.isEmpty(musicPanel.getMidiLocalPath());
    }

    public static final boolean LJJIJIIJI(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        return !TextUtils.isEmpty(musicPanel.getFullTrackLocalPath());
    }

    public static final String LJI(IImageModel iImageModel) {
        Intrinsics.checkNotNullParameter(iImageModel, "<this>");
        List<String> urls = iImageModel.getUrls();
        if (urls == null || !(!urls.isEmpty())) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
    }

    public static final IImageModel LJIIJ(IImageModel iImageModel) {
        Intrinsics.checkNotNullParameter(iImageModel, "<this>");
        String strLJI = LJI(iImageModel);
        if (strLJI == null || strLJI.length() <= 0) {
            return null;
        }
        return iImageModel;
    }

    public static final boolean LJIIJJI(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILJJIL(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        if (!LJJIJIIJI(musicPanel) && LJJII(musicPanel)) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILL(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        if (LJJIJIIJI(musicPanel) && !LJJII(musicPanel)) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIZILJ(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        if (LJIIJJI(musicPanel.getFullTrackLocalPath()) && LJIIJJI(musicPanel.getAccompanimentTrackLocalPath())) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIII(MusicPanel musicPanel) {
        String str;
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        C268450AXg c268450AXgLJIIIZ = musicPanel.getMusic().LJIIIZ();
        if (c268450AXgLJIIIZ != null) {
            str = c268450AXgLJIIIZ.LIZ;
        } else {
            str = null;
        }
        return !TextUtils.isEmpty(str);
    }

    public static final boolean LJJIIJ(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        return !Lists.isEmpty(musicPanel.getMusic().LJIILLIIL());
    }

    public static final boolean LJJIIZ(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        return !TextUtils.isEmpty(musicPanel.getMusic().LJIJJLI());
    }

    public static final boolean LJJIIZI(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        if (LJJIJIIJI(musicPanel) && LJJII(musicPanel)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIJ(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        if (LJJIJIIJIL(musicPanel) && LJJIII(musicPanel)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIJIIJIL(MusicPanel musicPanel) {
        String str;
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        C268450AXg c268450AXgLJIIL = musicPanel.getMusic().LJIIL();
        if (c268450AXgLJIIL != null) {
            str = c268450AXgLJIIL.LIZ;
        } else {
            str = null;
        }
        return !TextUtils.isEmpty(str);
    }

    public static final int LJIIIIZZ(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        if (LJJI(musicPanel.getMusic()) && !LJIIL(musicPanel)) {
            return RemoveSongSource.DownloadSongFail.getValue();
        }
        return RemoveSongSource.UNKNOWN.getValue();
    }

    public static final boolean LJIILIIL(MusicPanel musicPanel) {
        boolean z;
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        if (!LJIJ(musicPanel) && !LJIILLIIL(musicPanel)) {
            z = false;
        } else {
            z = true;
        }
        if (!FileUtils.checkFileExists(C648630PPm.LIZ() + File.separator + musicPanel.getMusic().LJIILIIL()) || !z) {
            return false;
        }
        return true;
    }

    public static final boolean LJJI(KtvMusic ktvMusic) {
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        Intrinsics.checkNotNullParameter(ktvMusic, "<this>");
        OrderInfo orderInfoLJJ = ktvMusic.LJJ();
        if (orderInfoLJJ != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null) {
            idString = interactiveSongUserInfo.getIdString();
        } else {
            idString = null;
        }
        return Intrinsics.areEqual(idString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
    }

    public static final boolean LJJIFFI(KtvMusic ktvMusic) {
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        Intrinsics.checkNotNullParameter(ktvMusic, "<this>");
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        OrderInfo orderInfoLJJ = ktvMusic.LJJ();
        if (orderInfoLJJ != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null) {
            idString = interactiveSongUserInfo.getIdString();
        } else {
            idString = null;
        }
        return Intrinsics.areEqual(currentUserIdStr, idString);
    }

    public static final void LIZIZ(TextView textView) {
        HostLargeFontParam hostLargeFontModeParams;
        if (textView != null) {
            int maxWidth = textView.getMaxWidth();
            if (C649420PSn.LIZJ()) {
                float fLIZ = C649420PSn.LIZ() + 0.1f;
                if (fLIZ > 1.0f) {
                    maxWidth = (int) (maxWidth / fLIZ);
                }
            }
            IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
            if (iMiddleWareHostContext != null && (hostLargeFontModeParams = iMiddleWareHostContext.getHostLargeFontModeParams()) != null && hostLargeFontModeParams.isViewZoomEnable()) {
                float fLIZIZ = C649420PSn.LIZIZ() + 0.1f;
                if (fLIZIZ > 1.0f) {
                    maxWidth = (int) (maxWidth / fLIZIZ);
                }
            }
            textView.setMaxWidth(maxWidth);
        }
    }

    public static final String LJ(long j) {
        String strRelease;
        String strRelease2;
        long j2 = 60;
        long j3 = j / j2;
        long j4 = j % j2;
        if (j3 >= 10) {
            strRelease = String.valueOf(j3);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(j3);
            strRelease = StringBuilderCache.release(sb);
        }
        if (j4 >= 10) {
            strRelease2 = String.valueOf(j4);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('0');
            sb2.append(j4);
            strRelease2 = StringBuilderCache.release(sb2);
        }
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119d93, strRelease, strRelease2);
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        return strLJJIIJ;
    }

    public static final boolean LJIIL(MusicPanel musicPanel) {
        boolean zLJIJ;
        boolean zLJIIJJI;
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        if (LJJIII(musicPanel) && LJJIJIIJIL(musicPanel)) {
            zLJIJ = LJIIZILJ(musicPanel);
        } else if (LJJIII(musicPanel)) {
            zLJIJ = LJIILLIIL(musicPanel);
        } else if (LJJIJIIJIL(musicPanel)) {
            zLJIJ = LJIJ(musicPanel);
        } else {
            zLJIJ = true;
        }
        if (LJJIIJ(musicPanel)) {
            zLJIIJJI = LJIIJJI(musicPanel.getLrcLocalPath());
        } else {
            zLJIIJJI = true;
        }
        boolean zCheckFileExists = FileUtils.checkFileExists(C648630PPm.LIZ() + File.separator + musicPanel.getMusic().LJIILIIL());
        if (KtvSettingHelper.LJ()) {
            if (zCheckFileExists && zLJIJ && zLJIIJJI) {
                return true;
            }
            return false;
        }
        if (zCheckFileExists && zLJIJ) {
            return true;
        }
        return false;
    }

    public static final void LIZJ(KtvMusic ktvMusic) {
        C268450AXg c268450AXgLJIIIZ;
        String str;
        C268450AXg c268450AXgLJIIIZ2;
        String str2;
        Intrinsics.checkNotNullParameter(ktvMusic, "<this>");
        if (LJII().contains(Long.valueOf(ktvMusic.LJIILIIL()))) {
            return;
        }
        C268450AXg c268450AXgLJIIL = ktvMusic.LJIIL();
        if (c268450AXgLJIIL != null && (((str = c268450AXgLJIIL.LIZ) == null || str.isEmpty()) && (c268450AXgLJIIIZ2 = ktvMusic.LJIIIZ()) != null && ((str2 = c268450AXgLJIIIZ2.LIZ) == null || str2.isEmpty()))) {
            LJII().add(Long.valueOf(ktvMusic.LJIILIIL()));
            C649390PSk.LJII(ktvMusic, MusicInfoError.SONG_FILE_MISSING);
        }
        List<String> listLJIILLIIL = ktvMusic.LJIILLIIL();
        if (listLJIILLIIL == null || listLJIILLIIL.isEmpty()) {
            LJII().add(Long.valueOf(ktvMusic.LJIILIIL()));
            C649390PSk.LJII(ktvMusic, MusicInfoError.LYRICS_FILE_MUSSING);
        }
        if (KtvMusic.I.getCurrentMusicDuration(ktvMusic) <= 0) {
            LJII().add(Long.valueOf(ktvMusic.LJIILIIL()));
            C649390PSk.LJII(ktvMusic, MusicInfoError.INVALID_DURATION);
        }
        if (ktvMusic.LJIILIIL() <= 0) {
            LJII().add(Long.valueOf(ktvMusic.LJIILIIL()));
            C649390PSk.LJII(ktvMusic, MusicInfoError.INVALID_ID);
        }
        String strLJIJJ = ktvMusic.LJIJJ();
        if (strLJIJJ == null || strLJIJJ.length() == 0) {
            LJII().add(Long.valueOf(ktvMusic.LJIILIIL()));
            C649390PSk.LJII(ktvMusic, MusicInfoError.INVALID_TITLE);
        }
        C268450AXg c268450AXgLJIIL2 = ktvMusic.LJIIL();
        if (c268450AXgLJIIL2 != null && c268450AXgLJIIL2.LIZJ <= 0 && (c268450AXgLJIIIZ = ktvMusic.LJIIIZ()) != null && c268450AXgLJIIIZ.LIZJ <= 0) {
            LJII().add(Long.valueOf(ktvMusic.LJIILIIL()));
            C649390PSk.LJII(ktvMusic, MusicInfoError.INVALID_AUDIO_ID);
        }
    }

    public static final void LJJIL(View view, boolean z) {
        String str;
        if (z) {
            str = "已收藏";
        } else {
            str = "未收藏";
        }
        LiveAccessibilityHelper.LIZ(view, str);
    }

    public static final void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        float fLIZ = C649420PSn.LIZ();
        if (fLIZ > 1.0f) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i2 = (int) (i * fLIZ);
            layoutParams.width = i2;
            layoutParams.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public static final int LJJIJL(C0AJY c0ajy, float f) {
        Intrinsics.checkNotNullParameter(c0ajy, "<this>");
        return Color.rgb((int) (c0ajy.LIZLLL() * f), (int) (c0ajy.LIZIZ() * f), (int) (c0ajy.LIZ() * f));
    }

    public static final Object LJJIJLIJ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i >= 0 && i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    public static final boolean LJIJJLI(KtvMusic ktvMusic, KtvMusic ktvMusic2) {
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        InteractiveSongUserInfo interactiveSongUserInfo2;
        Intrinsics.checkNotNullParameter(ktvMusic, "<this>");
        if (ktvMusic2 != null && ktvMusic.LJIILIIL() == ktvMusic2.LJIILIIL()) {
            OrderInfo orderInfoLJJ = ktvMusic.LJJ();
            String idString2 = null;
            if (orderInfoLJJ != null && (interactiveSongUserInfo2 = orderInfoLJJ.topUser) != null) {
                idString = interactiveSongUserInfo2.getIdString();
            } else {
                idString = null;
            }
            OrderInfo orderInfoLJJ2 = ktvMusic2.LJJ();
            if (orderInfoLJJ2 != null && (interactiveSongUserInfo = orderInfoLJJ2.topUser) != null) {
                idString2 = interactiveSongUserInfo.getIdString();
            }
            if (Intrinsics.areEqual(idString, idString2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final void LJJIZ(long j, View view) {
        long j2 = 60;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j / j2);
        sb.append((char) 20998);
        sb.append(j % j2);
        sb.append((char) 31186);
        LiveAccessibilityHelper.LIZ(view, StringBuilderCache.release(sb));
    }

    public static final boolean LJIJI(HashMap<String, ? extends IImageModel> map, HashMap<String, ? extends IImageModel> map2) {
        if (map == null && map2 == null) {
            return true;
        }
        if (map == null || map2 == null || map2.size() != map.size()) {
            return false;
        }
        Set<String> setKeySet = map2.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) setKeySet);
        Set<String> setKeySet2 = map.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        int i = 0;
        for (Object obj : CollectionsKt___CollectionsKt.toMutableList((Collection) setKeySet2)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (!Intrinsics.areEqual(CollectionsKt___CollectionsKt.getOrNull(mutableList, i), obj)) {
                return false;
            }
            i = i2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIL(com.bytedance.android.livesdk.message.model.MusicPanel r5, com.bytedance.android.livesdk.message.model.MusicPanel r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.properties.ReadOnlyProperty r2 = X.C668970Q5s.LLIIIZ
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C668970Q5s.LIZ
            r0 = 112(0x70, float:1.57E-43)
            r0 = r1[r0]
            r4 = 0
            java.lang.Object r0 = r2.getValue(r4, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L29
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r5.getMusic()
            if (r6 == 0) goto L24
            com.bytedance.android.livesdk.message.model.KtvMusic r4 = r6.getMusic()
        L24:
            boolean r0 = LJIJJLI(r0, r4)
            return r0
        L29:
            java.util.HashMap r1 = r5.getMultiChorusInfo()
            r3 = 1
            if (r1 == 0) goto L65
            if (r6 == 0) goto L63
            java.util.HashMap r0 = r6.getMultiChorusInfo()
        L36:
            boolean r0 = LJIJI(r1, r0)
            if (r0 != r3) goto L65
            r2 = 1
        L3d:
            boolean r1 = r5.isInChorus()
            if (r6 == 0) goto L61
            boolean r0 = r6.isInChorus()
        L47:
            if (r1 != r0) goto L5f
            r1 = 1
        L4a:
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r5.getMusic()
            if (r6 == 0) goto L54
            com.bytedance.android.livesdk.message.model.KtvMusic r4 = r6.getMusic()
        L54:
            boolean r0 = LJIJJLI(r0, r4)
            if (r2 == 0) goto L67
            if (r1 == 0) goto L67
            if (r0 == 0) goto L67
            return r3
        L5f:
            r1 = 0
            goto L4a
        L61:
            r0 = 0
            goto L47
        L63:
            r0 = r4
            goto L36
        L65:
            r2 = 0
            goto L3d
        L67:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIL(com.bytedance.android.livesdk.message.model.MusicPanel, com.bytedance.android.livesdk.message.model.MusicPanel):boolean");
    }

    public static final boolean LJIJJ(long j, KtvMusic ktvMusic, String otherUid) {
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        Intrinsics.checkNotNullParameter(ktvMusic, "<this>");
        Intrinsics.checkNotNullParameter(otherUid, "otherUid");
        if (ktvMusic.LJIILIIL() == j) {
            OrderInfo orderInfoLJJ = ktvMusic.LJJ();
            if (orderInfoLJJ != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null) {
                idString = interactiveSongUserInfo.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, otherUid)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
