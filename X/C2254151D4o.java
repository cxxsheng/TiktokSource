package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.familiar.portrait.strategy.FTPortraitDataRecordStrategy$onEnterFT$1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.1D4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254151D4o implements InterfaceC1024860cfR {
    public final Keva LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public final CopyOnWriteArraySet<String> LJ;
    public final CopyOnWriteArraySet<String> LJFF;
    public int LJI;
    public String LJII;

    @Override // X.InterfaceC1024860cfR
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1024860cfR
    public final String getTag() {
        return "FTPortraitDataRecordStrategy";
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJIIIIZZ() {
        this.LJ.clear();
        this.LJFF.clear();
        this.LJI = 0;
    }

    public final String LJIILL() {
        return AccountProxyService.userService().getCurUserId();
    }

    @Override // X.InterfaceC1024860cfR
    public final void LIZ() {
        this.LJII = null;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = false;
        this.LJ.clear();
        this.LJFF.clear();
        this.LJI = 0;
    }

    public final int LJIIZILJ() {
        Integer intOrNull;
        String strLJIILLIIL = LJIILLIIL(LJIL());
        if (strLJIILLIIL != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLJIILLIIL)) != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    public final String LJIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_avatar_time_");
        sb.append(LJIILL());
        return StringBuilderCache.release(sb);
    }

    public final String LJIJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_unread_num_");
        sb.append(LJIILL());
        return StringBuilderCache.release(sb);
    }

    public final String LJIJJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stay_duration_second_");
        sb.append(LJIILL());
        return StringBuilderCache.release(sb);
    }

    public final String LJIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("valid_vv_");
        sb.append(LJIILL());
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LJIJJLI() {
        Integer intOrNull;
        String[] strArrLIZIZ = C1024920cfX.LIZIZ(this.LIZ, LJIJJ());
        ArrayList arrayList = new ArrayList(strArrLIZIZ.length);
        for (String str : strArrLIZIZ) {
            if (str != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
            } else {
                intOrNull = null;
            }
            arrayList.add(intOrNull);
        }
        return arrayList;
    }

    public final String LJIILLIIL(String str) {
        return (String) ArraysKt___ArraysKt.firstOrNull(C1024920cfX.LIZIZ(this.LIZ, str));
    }

    public C2254151D4o(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        this.LIZ = keva;
        this.LJ = new CopyOnWriteArraySet<>();
        this.LJFF = new CopyOnWriteArraySet<>();
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJFF(C1024850cfQ avatarInfo) {
        Intrinsics.checkNotNullParameter(avatarInfo, "avatarInfo");
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        C1024920cfX.LIZ(this, LJIJ(), Integer.valueOf(NetworkUtils.getServerTime()), false, this.LIZ);
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJIIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        if (aid != null && aid.length() != 0 && aweme.isFromFamiliarCache() != 1) {
            this.LJFF.add(aid);
        }
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        if (aid != null && aid.length() != 0 && aweme.isFromFamiliarCache() != 1) {
            this.LJ.add(aid);
        }
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJI(boolean z) {
        int iIntValue;
        Aweme awemePrevious;
        String aid;
        Integer intOrNull;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter_ft_time_");
        sb.append(LJIILL());
        String strLJIILLIIL = LJIILLIIL(StringBuilderCache.release(sb));
        if (strLJIILLIIL != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLJIILLIIL)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        int serverTime = NetworkUtils.getServerTime() - iIntValue;
        if (iIntValue != 0 && serverTime > 0) {
            this.LJI += serverTime;
        }
        if (!z) {
            C1024920cfX.LIZ(this, LJIJJ(), Integer.valueOf(this.LJI), false, this.LIZ);
            int size = this.LJ.size();
            int size2 = this.LJFF.size();
            C1024920cfX.LIZ(this, LJIL(), Integer.valueOf(size), false, this.LIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("finish_valid_vv_");
            sb2.append(LJIILL());
            C1024920cfX.LIZ(this, StringBuilderCache.release(sb2), Integer.valueOf(size2), false, this.LIZ);
            InterfaceC1023790cdi interfaceC1023790cdiLIZJ = C1025110cfq.LIZJ();
            if (interfaceC1023790cdiLIZJ != null) {
                List<Aweme> listCt = interfaceC1023790cdiLIZJ.ct(FTFeedCRUDScene.FAMILIAR_PORTRAIT_DATA_RECORD);
                int i = 1;
                if (listCt != null && !listCt.isEmpty()) {
                    ListIterator<Aweme> listIterator = listCt.listIterator(listCt.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            awemePrevious = listIterator.previous();
                            Aweme aweme = awemePrevious;
                            if (aweme != null && aweme.getSource() == 0) {
                                break;
                            }
                        } else {
                            awemePrevious = null;
                            break;
                        }
                    }
                    Aweme aweme2 = awemePrevious;
                    if (aweme2 != null && (aid = aweme2.getAid()) != null && aid.length() != 0) {
                        if (!TextUtils.equals(aid, this.LJII)) {
                            if (this.LJ.contains(aid)) {
                                this.LJII = aid;
                                i = 2;
                            } else {
                                i = 3;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("unread_completed_");
                    sb3.append(LJIILL());
                    C1024920cfX.LIZ(this, StringBuilderCache.release(sb3), Integer.valueOf(i), false, this.LIZ);
                }
            }
        }
    }

    @Override // X.InterfaceC1024860cfR
    public final String[] LJIIIZ(Keva keva, String str) {
        return C1024920cfX.LIZIZ(keva, str);
    }

    @Override // X.InterfaceC1024860cfR
    public final void LIZIZ(int i, FamiliarDotType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == FamiliarDotType.TRUE_DOT_UNREAD) {
            int i2 = this.LIZIZ;
            String strLJIJI = LJIJI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show_unread_Time_");
            sb.append(LJIILL());
            this.LIZIZ = LJJ(i2, i, strLJIJI, StringBuilderCache.release(sb));
            return;
        }
        if (type != FamiliarDotType.TRUE_NUMBER_DOT_NEW_FRIEND) {
            return;
        }
        int i3 = this.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("show_new_friend_num_");
        sb2.append(LJIILL());
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("show_new_friend_time_");
        sb3.append(LJIILL());
        this.LIZJ = LJJ(i3, i, strRelease, StringBuilderCache.release(sb3));
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJIILIIL(String str, boolean z, boolean z2) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new FTPortraitDataRecordStrategy$onEnterFT$1(this, NetworkUtils.getServerTime(), null), 3, null);
        if (!z) {
            this.LJ.clear();
            this.LJFF.clear();
            this.LJI = 0;
        }
    }

    public final int LJJ(int i, int i2, String str, String str2) {
        if (i == 0) {
            C1024920cfX.LIZ(this, str, Integer.valueOf(i2), false, this.LIZ);
            C1024920cfX.LIZ(this, str2, Integer.valueOf(NetworkUtils.getServerTime()), false, this.LIZ);
            return i2;
        }
        if (i2 > i) {
            C1024920cfX.LIZ(this, str, Integer.valueOf(i2), true, this.LIZ);
            C1024920cfX.LIZ(this, str2, Integer.valueOf(NetworkUtils.getServerTime()), true, this.LIZ);
            return i2;
        }
        return i;
    }
}
