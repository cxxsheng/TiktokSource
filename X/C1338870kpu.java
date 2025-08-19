package X;

import com.bytedance.ies.ugc.aweme.category.utils.bean.PropertyInitMode;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.IFreeFlowMemberService;
import com.ss.android.ugc.aweme.detail.ab.DetailFeedPageSize;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

/* renamed from: X.0kpu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338870kpu extends AbstractC1338900kpx {
    public static final /* synthetic */ KProperty<Object>[] LJJIFFI;
    public final C1338970kq4 LJIIL;
    public final C1338970kq4 LJIILIIL;
    public final C1338970kq4 LJIILJJIL;
    public final C1338970kq4 LJIILL;
    public final C1338970kq4 LJIILLIIL;
    public final C1338970kq4 LJIIZILJ;
    public final C1338970kq4 LJIJ;
    public final C1338970kq4 LJIJI;
    public final C1338970kq4 LJIJJ;
    public final C1338970kq4 LJIJJLI;
    public final C1338970kq4 LJIL;
    public final C1338970kq4 LJJ;
    public final C1338970kq4 LJJI;

    public C1338870kpu() {
        this(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int LJI() {
        C1338970kq4 c1338970kq4 = this.LJIILL;
        KProperty<Object> property = LJJIFFI[3];
        c1338970kq4.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        return C0G0D.LJI((Integer) c1338970kq4.LIZ(this));
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1338870kpu.class, "rhapRetrieverNames", "getRhapRetrieverNames()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1338870kpu.class, "cursor", "getCursor()Ljava/lang/Long;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1338870kpu.class, "count", "getCount()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1338870kpu.class, "_type", "get_type()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1338870kpu.class, Scene.SCENE_SERVICE, "getScene()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1338870kpu.class, "isOrderFlow", "isOrderFlow()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1338870kpu.class, "locationPermission", "getLocationPermission()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1338870kpu.class, "videoCoverShrink", "getVideoCoverShrink()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C1338870kpu.class, "pageVersion", "getPageVersion()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(C1338870kpu.class, "awemeId", "getAwemeId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(C1338870kpu.class, "hasOriginMusicAweme", "getHasOriginMusicAweme()Ljava/lang/Boolean;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(C1338870kpu.class, "backUpMusicIds", "getBackUpMusicIds()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(C1338870kpu.class, "originMaterial", "getOriginMaterial()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(C1338870kpu.class, "effectSdkVersion", "getEffectSdkVersion()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(C1338870kpu.class, "featureBits", "getFeatureBits()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        MutablePropertyReference1Impl mutablePropertyReference1Impl13 = new MutablePropertyReference1Impl(C1338870kpu.class, "activityMobMap", "getActivityMobMap()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl13);
        LJJIFFI = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12, mutablePropertyReference1Impl13};
    }

    public /* synthetic */ C1338870kpu(int i) {
        this(new LinkedHashMap());
    }

    public final void LJII(Long l) {
        this.LJIILIIL.LIZJ(this, LJJIFFI[1], l);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1338870kpu(Map<String, Object> map) {
        Integer numValueOf;
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
        PropertyInitMode propertyInitMode = this.LIZ;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
        int i = C1ABJ.LIZ[propertyInitMode.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq4 = new C1338970kq4("rhap_retriever_names", orCreateKotlinClass);
        ((ArrayList) this.LIZIZ).add(c1338970kq4);
        this.LJIIL = c1338970kq4;
        PropertyInitMode propertyInitMode2 = this.LIZ;
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Long.class);
        int i2 = C1AB4.LIZ[propertyInitMode2.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    if (LIZJ("cursor", orCreateKotlinClass2) == null) {
                        LIZ(0L, "cursor", orCreateKotlinClass2);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                LIZ(0L, "cursor", orCreateKotlinClass2);
            }
        }
        C1338970kq4 c1338970kq42 = new C1338970kq4("cursor", orCreateKotlinClass2);
        ((ArrayList) this.LIZIZ).add(c1338970kq42);
        this.LJIILIIL = c1338970kq42;
        Integer numValueOf2 = Integer.valueOf(((Number) DetailFeedPageSize.LIZ.getValue()).intValue());
        PropertyInitMode propertyInitMode3 = this.LIZ;
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Integer.class);
        int i3 = C1AB6.LIZ[propertyInitMode3.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    if (LIZJ("count", orCreateKotlinClass3) == null) {
                        LIZ(numValueOf2, "count", orCreateKotlinClass3);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                LIZ(numValueOf2, "count", orCreateKotlinClass3);
            }
        }
        C1338970kq4 c1338970kq43 = new C1338970kq4("count", orCreateKotlinClass3);
        ((ArrayList) this.LIZIZ).add(c1338970kq43);
        this.LJIILJJIL = c1338970kq43;
        PropertyInitMode propertyInitMode4 = this.LIZ;
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Integer.class);
        int i4 = C1AB8.LIZ[propertyInitMode4.ordinal()];
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 == 3) {
                    if (LIZJ("type", orCreateKotlinClass4) == null) {
                        LIZ(0, "type", orCreateKotlinClass4);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                LIZ(0, "type", orCreateKotlinClass4);
            }
        }
        C1338970kq4 c1338970kq44 = new C1338970kq4("type", orCreateKotlinClass4);
        ((ArrayList) this.LIZIZ).add(c1338970kq44);
        this.LJIILL = c1338970kq44;
        PropertyInitMode propertyInitMode5 = this.LIZ;
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Integer.class);
        int i5 = C1ABL.LIZ[propertyInitMode5.ordinal()];
        if (i5 != 1 && i5 != 2 && i5 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq45 = new C1338970kq4(Scene.SCENE_SERVICE, orCreateKotlinClass5);
        ((ArrayList) this.LIZIZ).add(c1338970kq45);
        this.LJIILLIIL = c1338970kq45;
        IFreeFlowMemberService iFreeFlowMemberServiceLJIJI = FreeFlowMemberServiceImpl.LJIJI();
        if (iFreeFlowMemberServiceLJIJI != null) {
            numValueOf = Integer.valueOf(iFreeFlowMemberServiceLJIJI.LJIILLIIL());
        } else {
            numValueOf = null;
        }
        Integer numValueOf3 = Integer.valueOf(C0G0D.LJI(numValueOf));
        PropertyInitMode propertyInitMode6 = this.LIZ;
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Integer.class);
        int i6 = C1AB9.LIZ[propertyInitMode6.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    if (LIZJ("is_order_flow", orCreateKotlinClass6) == null) {
                        LIZ(numValueOf3, "is_order_flow", orCreateKotlinClass6);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                LIZ(numValueOf3, "is_order_flow", orCreateKotlinClass6);
            }
        }
        ((ArrayList) this.LIZIZ).add(new C1338970kq4("is_order_flow", orCreateKotlinClass6));
        Integer numValueOf4 = Integer.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0);
        PropertyInitMode propertyInitMode7 = this.LIZ;
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Integer.class);
        int i7 = C1ABB.LIZ[propertyInitMode7.ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 == 3) {
                    if (LIZJ("location_permission", orCreateKotlinClass7) == null) {
                        LIZ(numValueOf4, "location_permission", orCreateKotlinClass7);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                LIZ(numValueOf4, "location_permission", orCreateKotlinClass7);
            }
        }
        ((ArrayList) this.LIZIZ).add(new C1338970kq4("location_permission", orCreateKotlinClass7));
        String strLIZ = C1031303ts.LIZ();
        PropertyInitMode propertyInitMode8 = this.LIZ;
        KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(String.class);
        int i8 = C1ABD.LIZ[propertyInitMode8.ordinal()];
        if (i8 != 1) {
            if (i8 != 2) {
                if (i8 == 3) {
                    if (strLIZ != null && LIZJ("video_cover_shrink", orCreateKotlinClass8) == null) {
                        LIZ(strLIZ, "video_cover_shrink", orCreateKotlinClass8);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (strLIZ != null) {
                LIZ(strLIZ, "video_cover_shrink", orCreateKotlinClass8);
            }
        }
        ((ArrayList) this.LIZIZ).add(new C1338970kq4("video_cover_shrink", orCreateKotlinClass8));
        PropertyInitMode propertyInitMode9 = this.LIZ;
        KClass orCreateKotlinClass9 = Reflection.getOrCreateKotlinClass(Integer.class);
        int i9 = C1ABF.LIZ[propertyInitMode9.ordinal()];
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 == 3) {
                    if (LIZJ("page_version", orCreateKotlinClass9) == null) {
                        LIZ(0, "page_version", orCreateKotlinClass9);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                LIZ(0, "page_version", orCreateKotlinClass9);
            }
        }
        C1338970kq4 c1338970kq46 = new C1338970kq4("page_version", orCreateKotlinClass9);
        ((ArrayList) this.LIZIZ).add(c1338970kq46);
        this.LJIIZILJ = c1338970kq46;
        PropertyInitMode propertyInitMode10 = this.LIZ;
        KClass orCreateKotlinClass10 = Reflection.getOrCreateKotlinClass(String.class);
        int i10 = C1ABM.LIZ[propertyInitMode10.ordinal()];
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq47 = new C1338970kq4("entry_aweme_id", orCreateKotlinClass10);
        ((ArrayList) this.LIZIZ).add(c1338970kq47);
        this.LJIJ = c1338970kq47;
        Boolean bool = Boolean.FALSE;
        PropertyInitMode propertyInitMode11 = this.LIZ;
        KClass orCreateKotlinClass11 = Reflection.getOrCreateKotlinClass(Boolean.class);
        int i11 = C1ABH.LIZ[propertyInitMode11.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    if (LIZJ("has_origin_music_aweme", orCreateKotlinClass11) == null) {
                        LIZ(bool, "has_origin_music_aweme", orCreateKotlinClass11);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                LIZ(bool, "has_origin_music_aweme", orCreateKotlinClass11);
            }
        }
        C1338970kq4 c1338970kq48 = new C1338970kq4("has_origin_music_aweme", orCreateKotlinClass11);
        ((ArrayList) this.LIZIZ).add(c1338970kq48);
        this.LJIJI = c1338970kq48;
        PropertyInitMode propertyInitMode12 = this.LIZ;
        KClass orCreateKotlinClass12 = Reflection.getOrCreateKotlinClass(String.class);
        int i12 = C1ABN.LIZ[propertyInitMode12.ordinal()];
        if (i12 != 1 && i12 != 2 && i12 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq49 = new C1338970kq4("backup_music_ids", orCreateKotlinClass12);
        ((ArrayList) this.LIZIZ).add(c1338970kq49);
        this.LJIJJ = c1338970kq49;
        PropertyInitMode propertyInitMode13 = this.LIZ;
        KClass orCreateKotlinClass13 = Reflection.getOrCreateKotlinClass(String.class);
        int i13 = C1ABO.LIZ[propertyInitMode13.ordinal()];
        if (i13 != 1 && i13 != 2 && i13 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq410 = new C1338970kq4("original_material", orCreateKotlinClass13);
        ((ArrayList) this.LIZIZ).add(c1338970kq410);
        this.LJIJJLI = c1338970kq410;
        PropertyInitMode propertyInitMode14 = this.LIZ;
        KClass orCreateKotlinClass14 = Reflection.getOrCreateKotlinClass(String.class);
        int i14 = C1ABP.LIZ[propertyInitMode14.ordinal()];
        if (i14 != 1 && i14 != 2 && i14 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq411 = new C1338970kq4("effect_sdk_version", orCreateKotlinClass14);
        ((ArrayList) this.LIZIZ).add(c1338970kq411);
        this.LJIL = c1338970kq411;
        PropertyInitMode propertyInitMode15 = this.LIZ;
        KClass orCreateKotlinClass15 = Reflection.getOrCreateKotlinClass(String.class);
        int i15 = C1ABQ.LIZ[propertyInitMode15.ordinal()];
        if (i15 != 1 && i15 != 2 && i15 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq412 = new C1338970kq4("feature_bits", orCreateKotlinClass15);
        ((ArrayList) this.LIZIZ).add(c1338970kq412);
        this.LJJ = c1338970kq412;
        PropertyInitMode propertyInitMode16 = this.LIZ;
        KClass orCreateKotlinClass16 = Reflection.getOrCreateKotlinClass(String.class);
        int i16 = C1ABR.LIZ[propertyInitMode16.ordinal()];
        if (i16 != 1 && i16 != 2 && i16 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq413 = new C1338970kq4("activity_mob_map", orCreateKotlinClass16);
        ((ArrayList) this.LIZIZ).add(c1338970kq413);
        this.LJJI = c1338970kq413;
    }
}
