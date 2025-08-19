package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo;

import X.AbstractC1639400sed;
import X.C0Q60;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1611370rvQ;
import X.C1641900sif;
import X.C1642750sk2;
import X.C1643280skt;
import X.C1643510slG;
import X.C1643570slM;
import X.C1643770slg;
import X.C1646440spz;
import X.C1647590srq;
import X.C1650630swk;
import X.C17ZJ;
import X.C17ZK;
import X.C20924216nd;
import X.C20936016pX;
import X.C21201217rD;
import X.C658270Pl8;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643670slW;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import X.InterfaceC21148917im;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IImageTemplate;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftDataStorageService;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class GiftListRepo {
    public static final GiftListRepo LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static long LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static final ReadOnlyProperty LJFF;
    public static final Lazy LJI;
    public static final ReadOnlyProperty LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final Lazy LJIIJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftListRepo.class, "LIVE_GIFT_LIST_CALLBACK_SCHEDULER_OPT", "getLIVE_GIFT_LIST_CALLBACK_SCHEDULER_OPT()Z", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftListRepo.class, "LIVE_GIFT_LIST_REQUEST_ADVANCE_OPT", "getLIVE_GIFT_LIST_REQUEST_ADVANCE_OPT()Z", 0);
        Reflection.property1(propertyReference1Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2};
        LIZIZ = kPropertyArr;
        LIZ = new GiftListRepo();
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_gift_list_callback_scheduler_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(136));
        C0Q60 c0q602 = new C0Q60("live_gift_list_request_advance_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(138));
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(135));
        LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(137));
    }

    public static void LJIIJJI(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IGift iGift = (IGift) it.next();
                IImageModel image = iGift.getImage();
                if (image != null) {
                    LIZ.getClass();
                    LJIIL(image);
                }
                IImageModel leftLogo = iGift.getLeftLogo();
                if (leftLogo != null) {
                    LIZ.getClass();
                    LJIIL(leftLogo);
                }
                IImageModel rightTopSelectedLabel = iGift.getRightTopSelectedLabel();
                if (rightTopSelectedLabel != null) {
                    LIZ.getClass();
                    LJIIL(rightTopSelectedLabel);
                }
            }
        }
    }

    public static List LIZJ(List giftPages) {
        Intrinsics.checkNotNullParameter(giftPages, "giftPages");
        ArrayList arrayList = new ArrayList();
        Iterator it = giftPages.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            IGiftPage iGiftPage = (IGiftPage) it.next();
            if (iGiftPage.getDisplay()) {
                arrayList.addAll(iGiftPage.getGifts());
                break;
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (((Boolean) C1646440spz.LJJIIZ.getValue(null, C1646440spz.LIZ[29])).booleanValue()) {
            C1643280skt.LJ(arrayList2);
            C1643280skt.LJFF(arrayList2, false, null);
            C1643280skt.LIZIZ(arrayList2);
            return arrayList2;
        }
        C1643280skt.LJFF(arrayList2, false, null);
        C1643280skt.LJ(arrayList2);
        C1643280skt.LIZIZ(arrayList2);
        return arrayList2;
    }

    public static void LJFF(JSONObject jSONObject) throws JSONException {
        Integer numValueOf;
        long j;
        long j2;
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        JSONObject jSONObject2 = new JSONObject();
        GiftDataStorageService giftDataStorageServiceLIZIZ = C1641900sif.LIZIZ();
        Integer numValueOf2 = null;
        if (giftDataStorageServiceLIZIZ != null) {
            numValueOf = Integer.valueOf(giftDataStorageServiceLIZIZ.c);
        } else {
            numValueOf = null;
        }
        jSONObject2.put("send_count", numValueOf);
        GiftDataStorageService giftDataStorageServiceLIZIZ2 = C1641900sif.LIZIZ();
        if (giftDataStorageServiceLIZIZ2 != null) {
            numValueOf2 = Integer.valueOf(giftDataStorageServiceLIZIZ2.b);
        }
        jSONObject2.put("send_diamond", numValueOf2);
        GiftDataStorageService giftDataStorageServiceLIZIZ3 = C1641900sif.LIZIZ();
        long availableDiamonds = 0;
        if (giftDataStorageServiceLIZIZ3 != null) {
            j = giftDataStorageServiceLIZIZ3.d;
        } else {
            j = 0;
        }
        GiftDataStorageService giftDataStorageServiceLIZIZ4 = C1641900sif.LIZIZ();
        if (giftDataStorageServiceLIZIZ4 != null) {
            j2 = giftDataStorageServiceLIZIZ4.e;
        } else {
            j2 = 0;
        }
        if (j > 0) {
            jSONObject2.put("biggift", Float.valueOf(j2 / j));
        }
        IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService != null && (interfaceC21148917imRechargeCenter = iRechargeService.rechargeCenter()) != null) {
            availableDiamonds = interfaceC21148917imRechargeCenter.getAvailableDiamonds();
        }
        jSONObject2.put("available", availableDiamonds);
        jSONObject.put("gift_data", jSONObject2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJI(int r8) {
        /*
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo.LIZ
            r0.getClass()
            X.067i r0 = X.InterfaceC15980067j.LJJLIL
            r0.getClass()
            X.07bQ r1 = X.C15979067i.LIZ()
            java.lang.Class<X.0sjM> r0 = X.InterfaceC1642330sjM.class
            X.0frc r0 = X.C1486800ogV.LJ(r1, r0)
            X.0sjM r0 = (X.InterfaceC1642330sjM) r0
            if (r0 == 0) goto L47
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = r0.getRoom()
            if (r1 == 0) goto L48
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r1.getOwner()
            if (r0 == 0) goto L48
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r1.getOwner()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r6 = r0.getSecUid()
        L2f:
            if (r1 == 0) goto L44
            long r2 = r1.getId()
        L35:
            if (r1 == 0) goto L42
            int r7 = r1.getRoomLayout()
        L3b:
            r1 = 0
            r5 = 0
            r4 = r8
            LJII(r1, r2, r4, r5, r6, r7)
            return
        L42:
            r7 = 0
            goto L3b
        L44:
            r2 = 0
            goto L35
        L47:
            r1 = 0
        L48:
            java.lang.String r6 = ""
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo.LJI(int):void");
    }

    public static void LIZLLL(C1643570slM c1643570slM) {
        List<IGiftPage> list;
        List<IGift> gifts;
        IImageModel image;
        List<String> urls;
        List<String> domainList;
        if (!C21201217rD.LJ().getGiftImageOpt()) {
            C1642750sk2.LIZIZ = null;
            return;
        }
        IImageTemplate iImageTemplate = c1643570slM.LJI;
        if (iImageTemplate != null) {
            C1642750sk2.LIZIZ = iImageTemplate;
            List<String> domainList2 = iImageTemplate.getDomainList();
            if (domainList2 != null) {
                ArrayList arrayList = new ArrayList(domainList2);
                ArrayList<String> arrayList2 = C1642750sk2.LIZ;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
        }
        IImageTemplate iImageTemplate2 = c1643570slM.LJI;
        if (iImageTemplate2 != null && (domainList = iImageTemplate2.getDomainList()) != null && !domainList.isEmpty()) {
            List<IGiftPage> list2 = c1643570slM.LIZJ;
            if (list2 != null) {
                for (IGiftPage iGiftPage : list2) {
                    GiftListRepo giftListRepo = LIZ;
                    List<IGift> gifts2 = iGiftPage.getGifts();
                    iGiftPage.getPageName();
                    giftListRepo.getClass();
                    LJIIJJI(gifts2);
                }
            }
            List<IGift> list3 = c1643570slM.LIZ;
            if (list3 != null) {
                LIZ.getClass();
                LJIIJJI(list3);
            }
        }
        int giftImageCallbackCount = C21201217rD.LJ().getGiftImageCallbackCount();
        if (giftImageCallbackCount > 0 && (list = c1643570slM.LIZJ) != null) {
            int i = 0;
            for (IGiftPage iGiftPage2 : list) {
                if (iGiftPage2.getDisplay() && (gifts = iGiftPage2.getGifts()) != null) {
                    for (IGift iGift : gifts) {
                        if (iGift.isDisplayedOnPanel() && (iGift.getImage() == null || ((image = iGift.getImage()) != null && (urls = image.getUrls()) != null && urls.isEmpty()))) {
                            i++;
                        }
                    }
                }
            }
            if (i > giftImageCallbackCount) {
                LJ(i, "api");
            }
        }
    }

    public static void LJIIL(IImageModel imageModel) {
        String uri;
        ArrayList arrayList;
        String str;
        Map<String, String> defaultParams;
        String str2;
        Map<String, String> defaultParams2;
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        List<String> urls = imageModel.getUrls();
        if (urls == null || urls.isEmpty()) {
            if (imageModel.getUrls() == null) {
                imageModel.setUrls(new ArrayList<>());
            }
            if (imageModel.getUrls() != null && (uri = imageModel.getUri()) != null) {
                if (C1642750sk2.LIZIZ == null) {
                    arrayList = new ArrayList();
                } else {
                    arrayList = new ArrayList();
                    ArrayList<String> arrayList2 = C1642750sk2.LIZ;
                    if (arrayList2 != null) {
                        Iterator<String> it = arrayList2.iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            StringBuilder sb = new StringBuilder(105);
                            sb.append(next);
                            sb.append("/img/");
                            sb.append(uri);
                            sb.append(Constants.WAVE_SEPARATOR);
                            String str3 = C1642750sk2.LJFF;
                            if (str3 != null && str3.length() > 1) {
                                str = C1642750sk2.LJFF;
                            } else {
                                IImageTemplate iImageTemplate = C1642750sk2.LIZIZ;
                                if (iImageTemplate == null || (defaultParams = iImageTemplate.getDefaultParams()) == null || (str = defaultParams.get("tpl")) == null) {
                                    str = "tplv-obj";
                                }
                            }
                            sb.append(str);
                            sb.append(".");
                            String str4 = C1642750sk2.LJ;
                            if (str4 != null && str4.length() > 1) {
                                str2 = C1642750sk2.LJ;
                            } else if (C1642750sk2.LIZJ) {
                                str2 = LiveAudienceAvatarConfig.V2;
                            } else {
                                IImageTemplate iImageTemplate2 = C1642750sk2.LIZIZ;
                                if (iImageTemplate2 == null || (defaultParams2 = iImageTemplate2.getDefaultParams()) == null || (str2 = defaultParams2.get("format")) == null) {
                                    str2 = "png";
                                }
                            }
                            sb.append(str2);
                            arrayList.add(sb.toString());
                        }
                    }
                }
                imageModel.setUrls(arrayList);
            }
        }
    }

    public static void LJ(int i, String from) {
        Object objLJFF;
        int i2;
        Object objLJFF2;
        Intrinsics.checkNotNullParameter(from, "from");
        C1642750sk2.LIZLLL = false;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        Object objLJFF3 = null;
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftDataStorageService.class);
        } else {
            objLJFF = null;
        }
        GiftDataStorageService giftDataStorageService = (GiftDataStorageService) objLJFF;
        if (giftDataStorageService != null && (i2 = giftDataStorageService.j) < 1) {
            int i3 = i2 + 1;
            giftDataStorageService.j = i3;
            Pair[] pairArr = {TuplesKt.to("fail_count", String.valueOf(i)), TuplesKt.to("callback_count", String.valueOf(i3)), TuplesKt.to("from", from)};
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
            new C20924216nd(c1611370rvQYP0);
            ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF4 = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF4 != null) {
                ((InterfaceC20867216eR) objLJFF4).LLIZLLLIL("livesdk_gift_image_error_template", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                C17ZK.j4.getClass();
                GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
                if (giftPanelScopeLIZ != null) {
                    objLJFF2 = ScopeManager.LJFF(giftPanelScopeLIZ, C1647590srq.class);
                } else {
                    objLJFF2 = null;
                }
                C1647590srq c1647590srq = (C1647590srq) objLJFF2;
                if (c1647590srq != null) {
                    c1647590srq.LIZ(3, "");
                    return;
                }
                GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ2 != null) {
                    objLJFF3 = ScopeManager.LJFF(giftScopeLIZIZ2, InterfaceC1643670slW.class);
                }
                InterfaceC1643670slW interfaceC1643670slW = (InterfaceC1643670slW) objLJFF3;
                if (interfaceC1643670slW != null) {
                    interfaceC1643670slW.IZ0();
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public static void LIZIZ(int i, long j, boolean z) throws JSONException {
        Long lValueOf;
        IRoom room;
        if (i == -1) {
            return;
        }
        if (i == 2) {
            if (C1643510slG.LIZIZ().LIZLLL() != 0 && (C1643510slG.LIZIZ().LIZLLL() <= 0 || C1643510slG.LIZIZ().LIZIZ() > 0)) {
                if (C1643510slG.LIZIZ().LIZLLL() > 0) {
                    Long lValueOf2 = Long.valueOf(((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).b);
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                    if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
                        lValueOf = Long.valueOf(room.getRoomId());
                    } else {
                        lValueOf = null;
                    }
                    if (!Intrinsics.areEqual(lValueOf2, lValueOf) || C1643510slG.LIZIZ().LJI()) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (C1646440spz.LJ()) {
                ((AssetsService) C1486800ogV.LIZ(AssetsService.class)).LJJIIJZLJL(i, String.valueOf(j), "GiftListRepo1", z);
                return;
            } else {
                ((AssetsService) C1486800ogV.LIZ(AssetsService.class)).LJJIIZI(i, "GiftListRepo2", z);
                return;
            }
        }
        if (C1646440spz.LJ()) {
            ((AssetsService) C1486800ogV.LIZ(AssetsService.class)).LJJIIJZLJL(i, String.valueOf(j), "GiftListRepo3", z);
        } else {
            ((AssetsService) C1486800ogV.LIZ(AssetsService.class)).LJJIIZI(i, "GiftListRepo4", z);
        }
    }

    @JvmStatic
    public static final void LJII(AbstractC1639400sed abstractC1639400sed, long j, int i, boolean z, String str, int i2) {
        LJIIIIZZ(abstractC1639400sed, j, i, z, str, 0L, i2);
    }

    @JvmStatic
    public static final void LJIIIIZZ(AbstractC1639400sed abstractC1639400sed, long j, int i, boolean z, String str, long j2, int i2) {
        LJIIJ(abstractC1639400sed, j, j, 1, i, z, str, str, null, j2, i2, null, null, null, 0L, null, null, false, 260096);
    }

    public static void LJIIIZ(long j, long j2, int i, int i2, boolean z, String str, String str2, IEpisode iEpisode) {
        int roomLayout;
        IRoom room;
        LIZ.getClass();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
            roomLayout = room.getRoomLayout();
        } else {
            roomLayout = 0;
        }
        LJIIJ(null, j, j2, i, i2, z, str, str2, iEpisode, 0L, roomLayout, null, null, null, 0L, null, null, false, 260096);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0443 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(X.AbstractC1639400sed r61, final long r62, final long r64, final int r66, final int r67, final boolean r68, final java.lang.String r69, final java.lang.String r70, final com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode r71, final long r72, final int r74, java.util.List r75, java.lang.Long r76, java.lang.Integer r77, long r78, java.lang.String r80, java.util.Map r81, boolean r82, int r83) {
        /*
            Method dump skipped, instructions count: 1472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo.LJIIJ(X.0sed, long, long, int, int, boolean, java.lang.String, java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode, long, int, java.util.List, java.lang.Long, java.lang.Integer, long, java.lang.String, java.util.Map, boolean, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0132  */
    /* JADX WARN: Type inference failed for: r0v57, types: [X.0sl0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C1643570slM r40, boolean r41, long r42, long r44, final int r46, int r47, int r48, long r49, final X.AbstractC1639400sed r51, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType r52, boolean r53, java.util.List r54, java.lang.Integer r55, long r56, java.lang.String r58, java.lang.String r59, com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode r60, long r61, boolean r63, java.lang.String r64) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo.LIZ(X.0slM, boolean, long, long, int, int, int, long, X.0sed, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType, boolean, java.util.List, java.lang.Integer, long, java.lang.String, java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode, long, boolean, java.lang.String):void");
    }
}
