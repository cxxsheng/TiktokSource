package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.UserInfoFlipperLayout;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.list.UserTabList;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.core.BaseTabFlipper;
import com.bytedance.android.live.room.navi.userinfo_p.viewmodel.ElementMiddleVM;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorTabLabel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ryA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1613070ryA implements C07ZN {
    public final Context LIZIZ;
    public final DataCenter LIZJ;
    public final C1627510sLS LIZLLL;
    public final ViewGroup LJ;
    public final UserInfoFlipperLayout LJFF;
    public final UserInfoFlipperLayout LJI;
    public C1613080ryB LJII;
    public C1613090ryC LJIIIIZZ;
    public final UserTabList LJIIIZ;
    public final UserTabList LJIIJ;
    public final ArrayList<InterfaceC1613160ryJ<C1613040ry7>> LJIIJJI;
    public final ArrayList<InterfaceC1613160ryJ<C1613040ry7>> LJIIL;
    public final boolean LJIILIIL;
    public final CompositeDisposable LJIILJJIL;

    public final void LIZJ() {
        LIZLLL();
        this.LJIILJJIL.clear();
    }

    public final IRoom LIZ() {
        InterfaceC1591810rPs interfaceC1591810rPsLJI;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String idStr = null;
        IRoom iRoom = (IRoom) this.LIZJ.get("data_room", (String) null);
        if (iRoom == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cur room is null.room id :");
            C1627510sLS c1627510sLS = this.LIZLLL;
            if (c1627510sLS != null && (interfaceC1591810rPsLJI = C1689206ch.LJI(c1627510sLS)) != null && (room = interfaceC1591810rPsLJI.getRoom()) != null && (value = room.getValue()) != null) {
                idStr = value.getIdStr();
            }
            sb.append(idStr);
            ALogger.e("UserInfoWidgetAbility", StringBuilderCache.release(sb));
        }
        return iRoom;
    }

    public final void LIZLLL() {
        Iterator<InterfaceC1613160ryJ<C1613040ry7>> it = this.LJIIJJI.iterator();
        while (it.hasNext()) {
            it.next().reset();
        }
        this.LJIIJJI.clear();
        Iterator<InterfaceC1613160ryJ<C1613040ry7>> it2 = this.LJIIL.iterator();
        while (it2.hasNext()) {
            it2.next().reset();
        }
        this.LJIIL.clear();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.0ryB] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0ryC] */
    public final void LJ(int i) {
        final boolean z = this.LJIILIIL;
        final UserInfoFlipperLayout userInfoFlipperLayout = this.LJFF;
        final UserInfoFlipperLayout userInfoFlipperLayout2 = this.LJI;
        InterfaceC1614040rzj interfaceC1614040rzj = new InterfaceC1614040rzj(z, userInfoFlipperLayout, userInfoFlipperLayout2) { // from class: X.0ryk
            public final boolean LIZ;
            public final BaseTabFlipper LIZIZ;
            public final BaseTabFlipper LIZJ;
            public Integer LIZLLL;
            public BaseTabFlipper LJ;

            public static void LIZJ(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("no need to sync tab because: ");
                sb.append(str);
                ALogger.d("UserInfoTabFlipSynchronizer", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1614040rzj
            public final void LIZ(BaseTabFlipper wannaSyncFlipper) {
                Intrinsics.checkNotNullParameter(wannaSyncFlipper, "wannaSyncFlipper");
                BaseTabFlipper baseTabFlipper = this.LJ;
                Integer num = this.LIZLLL;
                this.LJ = null;
                this.LIZLLL = null;
                if (num != null) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("do sync tab,target pos is");
                    sb.append(iIntValue);
                    ALogger.i("UserInfoTabFlipSynchronizer", StringBuilderCache.release(sb));
                    if (baseTabFlipper != null) {
                        baseTabFlipper.LJIIIZ(iIntValue, true);
                    }
                    wannaSyncFlipper.LJIIIZ(iIntValue, true);
                    return;
                }
                ALogger.i("UserInfoTabFlipSynchronizer", "do sync tab,just show next");
                wannaSyncFlipper.LJIIIIZZ();
            }

            @Override // X.InterfaceC1614040rzj
            public final boolean LIZIZ(BaseTabFlipper wannaSyncFlipper) {
                BaseTabFlipper baseTabFlipper;
                int iLJFF;
                boolean z2;
                int i2;
                Intrinsics.checkNotNullParameter(wannaSyncFlipper, "wannaSyncFlipper");
                if (!this.LIZ) {
                    return false;
                }
                ALogger.d("UserInfoTabFlipSynchronizer", "judge is need to sync tab");
                if (Intrinsics.areEqual(this.LIZIZ, wannaSyncFlipper)) {
                    baseTabFlipper = this.LIZJ;
                } else {
                    baseTabFlipper = this.LIZIZ;
                }
                InterfaceC1613460ryn<? extends Object, ? extends InterfaceC1613920rzX> adapter = baseTabFlipper.getAdapter();
                if ((adapter instanceof InterfaceC1613460ryn) && adapter != null) {
                    InterfaceC1613460ryn<? extends Object, ? extends InterfaceC1613920rzX> adapter2 = wannaSyncFlipper.getAdapter();
                    if ((adapter2 instanceof InterfaceC1613460ryn) && adapter2 != null) {
                        View curDisplayView = wannaSyncFlipper.getCurDisplayView();
                        if (curDisplayView != null) {
                            iLJFF = wannaSyncFlipper.LJFF(curDisplayView);
                        } else {
                            iLJFF = -1;
                        }
                        int itemSize = adapter2.getItemSize();
                        if (iLJFF > 0) {
                            itemSize--;
                        }
                        if (itemSize != adapter.getItemSize()) {
                            LIZJ("the flipper tab item size is not same");
                            return false;
                        }
                        for (int i3 = 0; i3 < itemSize; i3++) {
                            if (iLJFF != -1 && i3 >= iLJFF) {
                                i2 = i3 + 1;
                            } else {
                                i2 = i3;
                            }
                            try {
                                if (!Intrinsics.areEqual(adapter.LJFF(i3), adapter2.LJFF(i2))) {
                                    LIZJ("the flipper data is not match");
                                    return false;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.fli.bu.tab44.use68", "shosytab", "java/lang/Exception", ProfileManager.VERSION);
                                LIZJ("compare tab data fail.error:" + e);
                                ALogger.e("UserInfoTabFlipSynchronizer", e);
                                return false;
                            }
                        }
                        View curDisplayView2 = baseTabFlipper.getCurDisplayView();
                        if (curDisplayView2 != null) {
                            this.LIZLLL = Integer.valueOf(baseTabFlipper.LJFF(curDisplayView2) + 1);
                            this.LJ = baseTabFlipper;
                            StringBuilder sb = new StringBuilder("should sync:");
                            if (this.LIZLLL != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            sb.append(z2);
                            ALogger.d("UserInfoTabFlipSynchronizer", sb.toString());
                            if (this.LIZLLL == null) {
                                return false;
                            }
                            return true;
                        }
                        LIZJ("the compare flipper does not display a tab now");
                        return false;
                    }
                    LIZJ("the flipper layout's adapter is null");
                    return false;
                }
                LIZJ("the compare flipper layout's adapter is null");
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(userInfoFlipperLayout, "firstTab");
                Intrinsics.checkNotNullParameter(userInfoFlipperLayout2, "second");
                this.LIZ = z;
                this.LIZIZ = userInfoFlipperLayout;
                this.LIZJ = userInfoFlipperLayout2;
            }
        };
        int i2 = 0;
        UserInfoFlipperLayout[] userInfoFlipperLayoutArr = {this.LJFF, this.LJI};
        do {
            userInfoFlipperLayoutArr[i2].setTabFlipSynchronizer(interfaceC1614040rzj);
            i2++;
        } while (i2 < 2);
        final UserTabList userTabList = this.LJIIIZ;
        final DataCenter dataCenter = this.LIZJ;
        final C1627510sLS c1627510sLS = this.LIZLLL;
        this.LJII = new AbstractC1613470ryo<C1613010ry4, InterfaceC1613920rzX>(userTabList, dataCenter, c1627510sLS) { // from class: X.0ryB
            public final List<C1613010ry4> LIZJ;
            public final DataCenter LIZLLL;

            @Override // X.InterfaceC1613460ryn
            public final int getItemSize() {
                return this.LIZJ.size();
            }

            @Override // X.InterfaceC1613460ryn
            public final C1613010ry4 LJFF(int i3) {
                return (C1613010ry4) C1613840rzP.LIZLLL(i3, this.LIZJ);
            }

            @Override // X.InterfaceC1613460ryn
            public final int s(Object data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return this.LIZJ.indexOf(data);
            }

            @Override // X.InterfaceC1613460ryn
            public final int getItemViewType(int i3) {
                AbstractC1612870rxq abstractC1612870rxq;
                C1613010ry4 c1613010ry4 = (C1613010ry4) C1613840rzP.LIZLLL(i3, this.LIZJ);
                if (c1613010ry4 != null) {
                    abstractC1612870rxq = c1613010ry4.LIZ;
                } else {
                    abstractC1612870rxq = null;
                }
                return C1612840rxn.LIZJ(1, abstractC1612870rxq);
            }

            @Override // X.InterfaceC1613460ryn
            public final CommonTabHolder t(int i3, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                DataCenter dataCenter2 = this.LIZLLL;
                return C1612840rxn.LIZ(dataCenter2, (IRoom) dataCenter2.get("data_room", (String) null), 1, i3, parent);
            }

            @Override // X.InterfaceC1613460ryn
            public final void u(InterfaceC1613920rzX vh, int i3) {
                CommonTabHolder commonTabHolder;
                Intrinsics.checkNotNullParameter(vh, "vh");
                if ((vh instanceof CommonTabHolder) && (commonTabHolder = (CommonTabHolder) vh) != null) {
                    commonTabHolder.LJIIIZ((C1613010ry4) C1613840rzP.LIZLLL(i3, this.LIZJ));
                }
            }

            {
                Intrinsics.checkNotNullParameter(userTabList, "tabsList");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LIZJ = userTabList;
                this.LIZLLL = dataCenter;
            }
        };
        final UserTabList userTabList2 = this.LJIIJ;
        final DataCenter dataCenter2 = this.LIZJ;
        final C1627510sLS c1627510sLS2 = this.LIZLLL;
        this.LJIIIIZZ = new AbstractC1613470ryo<C1613010ry4, InterfaceC1613920rzX>(userTabList2, dataCenter2, c1627510sLS2) { // from class: X.0ryC
            public final List<C1613010ry4> LIZJ;
            public final DataCenter LIZLLL;

            @Override // X.InterfaceC1613460ryn
            public final int getItemSize() {
                return this.LIZJ.size();
            }

            @Override // X.InterfaceC1613460ryn
            public final C1613010ry4 LJFF(int i3) {
                return (C1613010ry4) C1613840rzP.LIZLLL(i3, this.LIZJ);
            }

            @Override // X.InterfaceC1613460ryn
            public final int s(Object data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return this.LIZJ.indexOf(data);
            }

            @Override // X.InterfaceC1613460ryn
            public final int getItemViewType(int i3) {
                AbstractC1612870rxq abstractC1612870rxq;
                C1613010ry4 c1613010ry4 = (C1613010ry4) C1613840rzP.LIZLLL(i3, this.LIZJ);
                if (c1613010ry4 != null) {
                    abstractC1612870rxq = c1613010ry4.LIZ;
                } else {
                    abstractC1612870rxq = null;
                }
                return C1612840rxn.LIZJ(2, abstractC1612870rxq);
            }

            @Override // X.InterfaceC1613460ryn
            public final CommonTabHolder t(int i3, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                DataCenter dataCenter3 = this.LIZLLL;
                return C1612840rxn.LIZ(dataCenter3, (IRoom) dataCenter3.get("data_room", (String) null), 2, i3, parent);
            }

            @Override // X.InterfaceC1613460ryn
            public final void u(InterfaceC1613920rzX vh, int i3) {
                CommonTabHolder commonTabHolder;
                Intrinsics.checkNotNullParameter(vh, "vh");
                if ((vh instanceof CommonTabHolder) && (commonTabHolder = (CommonTabHolder) vh) != null) {
                    commonTabHolder.LJIIIZ((C1613010ry4) C1613840rzP.LIZLLL(i3, this.LIZJ));
                }
            }

            {
                Intrinsics.checkNotNullParameter(userTabList2, "tabsList");
                Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                this.LIZJ = userTabList2;
                this.LIZLLL = dataCenter2;
            }
        };
        this.LJFF.setAdapter(this.LJII);
        this.LJI.setAdapter(this.LJIIIIZZ);
        LIZIZ(i);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0ry9] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0ry9] */
    public final void LIZIZ(int i) {
        InterfaceC1612480rxD interfaceC1612480rxDLIZ;
        ElementMiddleVM elementMiddleVMNg0;
        InterfaceC1616790s4A interfaceC1616790s4A;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initFlipperData,the anchor yan type is ");
        sb.append(i);
        ALogger.d("UserInfoTabManager", StringBuilderCache.release(sb));
        DataCenter dataCenter = this.LIZJ;
        final IRoom iRoomLIZ = LIZ();
        Map<Class<? extends C1613180ryL>, Integer> map = C1612840rxn.LIZ;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        DataCenterMiddlewareExKt.isMiddlewarePortrait(dataCenter, true);
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1613300ryX[]{new AbstractC1613300ryX() { // from class: X.0ryH
            @Override // X.InterfaceC1612920rxv
            public final C1613010ry4 LIZIZ(Object obj) {
                ((Number) obj).intValue();
                return new C1613010ry4(C1613190ryM.LIZIZ);
            }

            @Override // X.InterfaceC1612920rxv
            public final boolean LIZ(int i2, Object obj, boolean z) {
                ((Number) obj).intValue();
                if (!z && i2 == 1) {
                    return true;
                }
                return false;
            }
        }, new AbstractC1613300ryX() { // from class: X.0ryG
            public final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 5});

            @Override // X.InterfaceC1612920rxv
            public final C1613010ry4 LIZIZ(Object obj) {
                ((Number) obj).intValue();
                return new C1613010ry4(new C1613180ryL() { // from class: X.0ryW
                });
            }

            @Override // X.InterfaceC1612920rxv
            public final boolean LIZ(int i2, Object obj, boolean z) {
                int iIntValue = ((Number) obj).intValue();
                if ((z || i2 != 1) && ((iIntValue == 10 && z) || this.LIZ.contains(Integer.valueOf(iIntValue)))) {
                    return true;
                }
                return false;
            }
        }, new AbstractC1613300ryX() { // from class: X.0ryF
            public final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 6});

            @Override // X.InterfaceC1612920rxv
            public final C1613010ry4 LIZIZ(Object obj) {
                ((Number) obj).intValue();
                return new C1613010ry4(new C1613180ryL() { // from class: X.0ryV
                });
            }

            @Override // X.InterfaceC1612920rxv
            public final boolean LIZ(int i2, Object obj, boolean z) {
                int iIntValue = ((Number) obj).intValue();
                if ((z || i2 != 1) && ((iIntValue == 11 && !z) || this.LIZ.contains(Integer.valueOf(iIntValue)))) {
                    return true;
                }
                return false;
            }
        }, new AbstractC1613300ryX() { // from class: X.0ryI
            @Override // X.InterfaceC1612920rxv
            public final C1613010ry4 LIZIZ(Object obj) {
                ((Number) obj).intValue();
                return new C1613010ry4(new C1613180ryL() { // from class: X.0ryN
                });
            }

            @Override // X.InterfaceC1612920rxv
            public final boolean LIZ(int i2, Object obj, boolean z) {
                if (((Number) obj).intValue() == 10 && z) {
                    return true;
                }
                return false;
            }
        }, new AbstractC1613300ryX() { // from class: X.0ryE
            public final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 5, 6});

            @Override // X.InterfaceC1612920rxv
            public final C1613010ry4 LIZIZ(Object obj) {
                ((Number) obj).intValue();
                return new C1613010ry4(new C1613180ryL() { // from class: X.0ryK
                });
            }

            @Override // X.InterfaceC1612920rxv
            public final boolean LIZ(int i2, Object obj, boolean z) {
                int iIntValue = ((Number) obj).intValue();
                if (z || i2 != 1) {
                    if (iIntValue == 11) {
                        if (!z) {
                            return true;
                        }
                    } else if (iIntValue == 10 && z) {
                        return true;
                    }
                    if (this.LIZ.contains(Integer.valueOf(iIntValue))) {
                        return true;
                    }
                }
                return false;
            }
        }, new AbstractC1613300ryX(iRoomLIZ) { // from class: X.0ryD
            public final IRoom LIZ;

            {
                this.LIZ = iRoomLIZ;
            }

            @Override // X.InterfaceC1612920rxv
            public final C1613010ry4 LIZIZ(Object obj) {
                Integer numValueOf;
                AnchorTabLabel anchorTabLabel;
                AnchorTabLabel anchorTabLabel2;
                ((Number) obj).intValue();
                IRoom iRoom = this.LIZ;
                Integer numValueOf2 = null;
                if (iRoom != null && (anchorTabLabel2 = iRoom.getAnchorTabLabel()) != null) {
                    numValueOf = Integer.valueOf(anchorTabLabel2.style);
                } else {
                    numValueOf = null;
                }
                int i2 = AnchorTabLabel.IMAGE_STYLE;
                if (numValueOf != null && numValueOf.intValue() == i2) {
                    return new C1613010ry4(new C1613180ryL() { // from class: X.0ryQ
                    });
                }
                int i3 = AnchorTabLabel.IMAGE_AND_TEXT_STYLE;
                if (numValueOf != null && numValueOf.intValue() == i3) {
                    return new C1613010ry4(new C1613180ryL() { // from class: X.0ryR
                    });
                }
                int i4 = AnchorTabLabel.TEXT_STYLE;
                if (numValueOf != null && numValueOf.intValue() == i4) {
                    return new C1613010ry4(new C1613180ryL() { // from class: X.0ryS
                    });
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("illegal label style: ");
                IRoom iRoom2 = this.LIZ;
                if (iRoom2 != null && (anchorTabLabel = iRoom2.getAnchorTabLabel()) != null) {
                    numValueOf2 = Integer.valueOf(anchorTabLabel.style);
                }
                sb2.append(numValueOf2);
                ALogger.i("AudienceMultiFormatInitDataLoader", StringBuilderCache.release(sb2));
                return new C1613010ry4(new C1613180ryL() { // from class: X.0ryQ
                });
            }

            @Override // X.InterfaceC1612920rxv
            public final boolean LIZ(int i2, Object obj, boolean z) {
                IRoom iRoom;
                int iIntValue = ((Number) obj).intValue();
                if (!z && i2 == 2 && (iRoom = this.LIZ) != null && iRoom.getAnchorTabLabel() != null) {
                    if (iIntValue == 8 || iIntValue == 9) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }});
        this.LJIIIZ.clear();
        C1613080ryB c1613080ryB = this.LJII;
        if (c1613080ryB != null) {
            c1613080ryB.h7();
        }
        this.LJIIJ.clear();
        C1613090ryC c1613090ryC = this.LJIIIIZZ;
        if (c1613090ryC != null) {
            c1613090ryC.h7();
        }
        if (!this.LJIILIIL) {
            this.LJIIIZ.add(new C1613010ry4(C1613190ryM.LIZIZ));
        }
        UserTabList userTabList = this.LJIIIZ;
        DataCenter dataCenter2 = this.LIZJ;
        LIZ();
        userTabList.addAll(C1612840rxn.LIZLLL(listListOf, i, 1, dataCenter2));
        UserTabList userTabList2 = this.LJIIJ;
        DataCenter dataCenter3 = this.LIZJ;
        LIZ();
        userTabList2.addAll(C1612840rxn.LIZLLL(listListOf, i, 2, dataCenter3));
        C1613080ryB c1613080ryB2 = this.LJII;
        if (c1613080ryB2 != null) {
            c1613080ryB2.h7();
        }
        C1613090ryC c1613090ryC2 = this.LJIIIIZZ;
        if (c1613090ryC2 != null) {
            c1613090ryC2.h7();
        }
        UserInfoFlipperLayout userInfoFlipperLayout = this.LJFF;
        userInfoFlipperLayout.b = true;
        if (!userInfoFlipperLayout.LJI()) {
            userInfoFlipperLayout.e = null;
            userInfoFlipperLayout.LJIIIZ(0, true);
        }
        UserInfoFlipperLayout userInfoFlipperLayout2 = this.LJI;
        userInfoFlipperLayout2.b = true;
        if (!userInfoFlipperLayout2.LJI()) {
            userInfoFlipperLayout2.e = null;
            userInfoFlipperLayout2.LJIIIZ(0, true);
        }
        LIZLLL();
        this.LJIIJJI.addAll(C1612840rxn.LIZIZ(i, 1, this.LIZIZ, this.LIZJ, this.LIZLLL, LIZ()));
        this.LJIIL.addAll(C1612840rxn.LIZIZ(i, 2, this.LIZIZ, this.LIZJ, this.LIZLLL, LIZ()));
        final UserTabList userTabList3 = this.LJIIIZ;
        final UserInfoFlipperLayout userInfoFlipperLayout3 = this.LJFF;
        final C1613080ryB c1613080ryB3 = this.LJII;
        ?? r2 = new InterfaceC1613050ry8<C1613040ry7>() { // from class: X.0ry9
            @Override // X.InterfaceC1613050ry8
            public final boolean LIZ(Class<? extends AbstractC1612870rxq> tabType) {
                Class<?> cls;
                InterfaceC1613350ryc interfaceC1613350rycLIZIZ;
                AbstractC1612870rxq tabType2;
                Intrinsics.checkNotNullParameter(tabType, "tabType");
                View curDisplayView = userInfoFlipperLayout3.getCurDisplayView();
                if (curDisplayView != null && (interfaceC1613350rycLIZIZ = C1613840rzP.LIZIZ(curDisplayView)) != null && (tabType2 = interfaceC1613350rycLIZIZ.getTabType()) != null) {
                    cls = tabType2.getClass();
                } else {
                    cls = null;
                }
                return Intrinsics.areEqual(cls, tabType);
            }

            @Override // X.InterfaceC1613050ry8
            public final void onChange(C1613040ry7 c1613040ry7) {
                C1613040ry7 data = c1613040ry7;
                Intrinsics.checkNotNullParameter(data, "data");
                C1613070ryA c1613070ryA = this;
                List<C1613010ry4> list = userTabList3;
                InterfaceC1613460ryn<C1613010ry4, InterfaceC1613920rzX> interfaceC1613460ryn = c1613080ryB3;
                UserInfoFlipperLayout userInfoFlipperLayout4 = userInfoFlipperLayout3;
                c1613070ryA.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("change tab dataSet.the operate is ");
                sb2.append(data.LIZ.getClass());
                sb2.append("\tthe tabData is ");
                sb2.append(data.LIZIZ);
                ALogger.d("UserInfoTabManager", StringBuilderCache.release(sb2));
                AbstractC1613310ryY abstractC1613310ryY = data.LIZ;
                if (abstractC1613310ryY instanceof C1613320ryZ) {
                    list.add(data.LIZIZ);
                    if (interfaceC1613460ryn != null) {
                        interfaceC1613460ryn.h7();
                    }
                    if (data.LIZJ) {
                        userInfoFlipperLayout4.LJIIIZ(list.indexOf(data.LIZIZ), data.LIZLLL);
                        return;
                    }
                    return;
                }
                if (abstractC1613310ryY instanceof C1613340ryb) {
                    list.remove(data.LIZIZ);
                    if (interfaceC1613460ryn == null) {
                        return;
                    }
                    interfaceC1613460ryn.h7();
                    return;
                }
                if (abstractC1613310ryY instanceof C1613330rya) {
                    Integer num = data.LJ;
                    if (num == null) {
                        return;
                    }
                    int iIntValue = num.intValue();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("reload tab and the render type is ");
                    sb3.append(iIntValue);
                    ALogger.d("UserInfoTabManager", StringBuilderCache.release(sb3));
                    c1613070ryA.LIZIZ(iIntValue);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        };
        Iterator<InterfaceC1613160ryJ<C1613040ry7>> it = this.LJIIJJI.iterator();
        while (it.hasNext()) {
            InterfaceC1613160ryJ<C1613040ry7> next = it.next();
            next.LIZIZ(r2);
            next.LIZ();
        }
        final UserTabList userTabList4 = this.LJIIJ;
        final UserInfoFlipperLayout userInfoFlipperLayout4 = this.LJI;
        final C1613090ryC c1613090ryC3 = this.LJIIIIZZ;
        ?? r22 = new InterfaceC1613050ry8<C1613040ry7>() { // from class: X.0ry9
            @Override // X.InterfaceC1613050ry8
            public final boolean LIZ(Class<? extends AbstractC1612870rxq> tabType) {
                Class<?> cls;
                InterfaceC1613350ryc interfaceC1613350rycLIZIZ;
                AbstractC1612870rxq tabType2;
                Intrinsics.checkNotNullParameter(tabType, "tabType");
                View curDisplayView = userInfoFlipperLayout4.getCurDisplayView();
                if (curDisplayView != null && (interfaceC1613350rycLIZIZ = C1613840rzP.LIZIZ(curDisplayView)) != null && (tabType2 = interfaceC1613350rycLIZIZ.getTabType()) != null) {
                    cls = tabType2.getClass();
                } else {
                    cls = null;
                }
                return Intrinsics.areEqual(cls, tabType);
            }

            @Override // X.InterfaceC1613050ry8
            public final void onChange(C1613040ry7 c1613040ry7) {
                C1613040ry7 data = c1613040ry7;
                Intrinsics.checkNotNullParameter(data, "data");
                C1613070ryA c1613070ryA = this;
                List<C1613010ry4> list = userTabList4;
                InterfaceC1613460ryn<C1613010ry4, InterfaceC1613920rzX> interfaceC1613460ryn = c1613090ryC3;
                UserInfoFlipperLayout userInfoFlipperLayout42 = userInfoFlipperLayout4;
                c1613070ryA.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("change tab dataSet.the operate is ");
                sb2.append(data.LIZ.getClass());
                sb2.append("\tthe tabData is ");
                sb2.append(data.LIZIZ);
                ALogger.d("UserInfoTabManager", StringBuilderCache.release(sb2));
                AbstractC1613310ryY abstractC1613310ryY = data.LIZ;
                if (abstractC1613310ryY instanceof C1613320ryZ) {
                    list.add(data.LIZIZ);
                    if (interfaceC1613460ryn != null) {
                        interfaceC1613460ryn.h7();
                    }
                    if (data.LIZJ) {
                        userInfoFlipperLayout42.LJIIIZ(list.indexOf(data.LIZIZ), data.LIZLLL);
                        return;
                    }
                    return;
                }
                if (abstractC1613310ryY instanceof C1613340ryb) {
                    list.remove(data.LIZIZ);
                    if (interfaceC1613460ryn == null) {
                        return;
                    }
                    interfaceC1613460ryn.h7();
                    return;
                }
                if (abstractC1613310ryY instanceof C1613330rya) {
                    Integer num = data.LJ;
                    if (num == null) {
                        return;
                    }
                    int iIntValue = num.intValue();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("reload tab and the render type is ");
                    sb3.append(iIntValue);
                    ALogger.d("UserInfoTabManager", StringBuilderCache.release(sb3));
                    c1613070ryA.LIZIZ(iIntValue);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        };
        Iterator<InterfaceC1613160ryJ<C1613040ry7>> it2 = this.LJIIL.iterator();
        while (it2.hasNext()) {
            InterfaceC1613160ryJ<C1613040ry7> next2 = it2.next();
            next2.LIZIZ(r22);
            next2.LIZ();
        }
        if (!this.LJIILIIL && this.LJIIJ.isEmpty() && (!this.LJIIIZ.isEmpty()) && (interfaceC1612480rxDLIZ = C1612450rxA.LIZ()) != null && (elementMiddleVMNg0 = interfaceC1612480rxDLIZ.ng0()) != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) elementMiddleVMNg0.f6170m.LIZ(elementMiddleVMNg0, ElementMiddleVM.n[11])) != null) {
            interfaceC1616790s4A.LIZ(Unit.INSTANCE);
        }
    }

    public C1613070ryA(Context context, DataCenter dataCenter, C1627510sLS c1627510sLS, ViewGroup userNameLayout) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(userNameLayout, "userNameLayout");
        this.LIZIZ = context;
        this.LIZJ = dataCenter;
        this.LIZLLL = c1627510sLS;
        this.LJ = userNameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(userNameLayout, R.id.isl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJFF = (UserInfoFlipperLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(userNameLayout, R.id.xk4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJI = (UserInfoFlipperLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIIIZ = new UserTabList();
        this.LJIIJ = new UserTabList();
        this.LJIIJJI = new ArrayList<>();
        this.LJIIL = new ArrayList<>();
        this.LJIILIIL = DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false);
        this.LJIILJJIL = new CompositeDisposable();
    }
}
