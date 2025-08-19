package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.FlashbackSubtype;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import com.ss.android.ugc.aweme.message2.onlinelist.fold.SkylightFolderRepository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0mAX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390100mAX {
    public static HashMap LIZ() {
        HashMap map = new HashMap();
        map.put(3, new InterfaceC1852830yCs() { // from class: X.0m8t
            public boolean LIZ;
            public final String LIZIZ;

            @Override // X.InterfaceC1852830yCs
            public final String name() {
                return "flash_back";
            }

            @Override // X.InterfaceC1852830yCs
            public final Integer LIZIZ() {
                return 1;
            }

            {
                C1864960yWR c1864960yWR = C1864940yWP.LIZ;
                this.LIZIZ = C1864940yWP.LIZLLL;
            }

            @Override // X.InterfaceC1852830yCs
            public final String LIZJ(List<? extends BaseInfo> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                if (this.LIZ) {
                    return this.LIZIZ;
                }
                return null;
            }

            @Override // X.InterfaceC1852830yCs
            public final boolean LIZ(List<? extends BaseInfo> data) {
                IconInfo iconInfo;
                Intrinsics.checkNotNullParameter(data, "data");
                int i = 0;
                for (BaseInfo baseInfo : data) {
                    int i2 = i + 1;
                    String str = null;
                    if ((baseInfo instanceof IconInfo) && (iconInfo = (IconInfo) baseInfo) != null) {
                        if (i >= SkylightFolderRepository.LJI) {
                            break;
                        }
                        if (iconInfo.LJJI() != TopWindowType.PastMemory.getType()) {
                            continue;
                        } else {
                            Map<String, String> mapLJIIJ = iconInfo.LJIIJ();
                            if (mapLJIIJ != null) {
                                str = mapLJIIJ.get("subtype");
                            }
                            if (!Intrinsics.areEqual(str, String.valueOf(FlashbackSubtype.PROMOTE.getSubtype())) && !Intrinsics.areEqual(iconInfo.LJIJJLI(), Boolean.FALSE)) {
                                C1851220yAH c1851220yAH = C1851220yAH.LIZ;
                                int iLJJI = iconInfo.LJJI();
                                String strValueOf = String.valueOf(iconInfo.LJJIFFI());
                                c1851220yAH.getClass();
                                if (!C1851220yAH.LIZLLL(iLJJI, strValueOf)) {
                                    this.LIZ = true;
                                    return true;
                                }
                            }
                        }
                    }
                    i = i2;
                }
                this.LIZ = false;
                return false;
            }
        });
        map.put(2, new InterfaceC1852830yCs() { // from class: X.0mAW
            public int LIZ;
            public final String LIZIZ;

            @Override // X.InterfaceC1852830yCs
            public final String name() {
                return "close_friend_moment";
            }

            {
                C1864960yWR c1864960yWR = C1864940yWP.LIZ;
                this.LIZIZ = C1864940yWP.LJ;
            }

            @Override // X.InterfaceC1852830yCs
            public final Integer LIZIZ() {
                int i = this.LIZ;
                if (i == 0) {
                    return null;
                }
                return Integer.valueOf(i);
            }

            @Override // X.InterfaceC1852830yCs
            public final String LIZJ(List<? extends BaseInfo> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                int i = this.LIZ;
                if (i <= 0) {
                    return null;
                }
                String str = this.LIZIZ;
                C1864960yWR c1864960yWR = C1864940yWP.LIZ;
                return StringsKt__StringsJVMKt.replace$default(str, C1864940yWP.LIZIZ, String.valueOf(i), false, 4, (Object) null);
            }

            @Override // X.InterfaceC1852830yCs
            public final boolean LIZ(List<? extends BaseInfo> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ = 0;
                for (BaseInfo baseInfo : data) {
                    if ((baseInfo instanceof RecommendFriendsInfo) && PlatformAbility.LIZIZ.getMoment().LJJJJJL(baseInfo) == 2) {
                        this.LIZ++;
                    }
                }
                if (this.LIZ <= 0) {
                    return false;
                }
                return true;
            }
        });
        if (C962640b35.LIZLLL) {
            map.put(1, new InterfaceC1852830yCs() { // from class: X.0mAY
                public int LIZ;
                public final String LIZIZ;

                @Override // X.InterfaceC1852830yCs
                public final String name() {
                    return "online_friends";
                }

                {
                    C1864960yWR c1864960yWR = C1864940yWP.LIZ;
                    this.LIZIZ = C1864940yWP.LJFF;
                }

                @Override // X.InterfaceC1852830yCs
                public final Integer LIZIZ() {
                    int i = this.LIZ;
                    if (i == 0) {
                        return null;
                    }
                    return Integer.valueOf(i);
                }

                @Override // X.InterfaceC1852830yCs
                public final String LIZJ(List<? extends BaseInfo> data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    int i = this.LIZ;
                    if (i <= 0) {
                        return null;
                    }
                    String str = this.LIZIZ;
                    C1864960yWR c1864960yWR = C1864940yWP.LIZ;
                    return StringsKt__StringsJVMKt.replace$default(str, C1864940yWP.LIZIZ, String.valueOf(i), false, 4, (Object) null);
                }

                @Override // X.InterfaceC1852830yCs
                public final boolean LIZ(List<? extends BaseInfo> data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    this.LIZ = 0;
                    for (BaseInfo baseInfo : data) {
                        if (baseInfo instanceof RecommendFriendsInfo) {
                            RecommendFriendsInfo info = (RecommendFriendsInfo) baseInfo;
                            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                            Intrinsics.checkNotNullParameter(info, "info");
                            UserActiveStatusManager userActiveStatusManager2 = UserActiveStatusManager.LIZ;
                            String strLJIIL = info.LJIIL();
                            if (strLJIIL == null) {
                                strLJIIL = "";
                            }
                            if (UserActiveStatusManager.LJJ(strLJIIL)) {
                                this.LIZ++;
                            }
                        }
                    }
                    if (this.LIZ <= 0) {
                        return false;
                    }
                    return true;
                }
            });
        }
        map.put(0, new InterfaceC1852830yCs() { // from class: X.0m8u
            @Override // X.InterfaceC1852830yCs
            public final boolean LIZ(List<? extends BaseInfo> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return true;
            }

            @Override // X.InterfaceC1852830yCs
            public final Integer LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC1852830yCs
            public final String LIZJ(List<? extends BaseInfo> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return "";
            }

            @Override // X.InterfaceC1852830yCs
            public final String name() {
                return null;
            }
        });
        return map;
    }
}
