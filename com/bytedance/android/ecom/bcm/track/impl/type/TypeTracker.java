package com.bytedance.android.ecom.bcm.track.impl.type;

import X.AbstractC2303671Eza;
import X.C2303321Ez1;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.btm.impl.chain.BtmChainRecorder;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class TypeTracker extends AbstractC2303671Eza {
    static {
        new Object() { // from class: X.0NCM
        };
    }

    public static String LJFF(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str == null) {
                Intrinsics.throwNpe();
            }
            return str;
        }
        return "unknow";
    }

    public static boolean LJI(String str) {
        return CollectionsKt___CollectionsKt.contains(Setting.LIZ.LIZ().LJIIIIZZ(), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01f1  */
    @Override // X.AbstractC2303671Eza, X.InterfaceC2303681Ezb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.btm.api.model.IBtmModel r20, X.C2303641EzX r21, com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.bcm.track.impl.type.TypeTracker.LIZ(com.bytedance.android.btm.api.model.IBtmModel, X.1EzX, com.bytedance.android.ecom.bcm.track.api.const.AppendScene):void");
    }

    public static Pair LJ(BcmRawChain bcmRawChain, final int i, boolean z, BcmRawChain.Item item) {
        int size;
        List<BcmRawChain.Item> list;
        final BcmRawChain.Item item2;
        String strOptString$default;
        String pageId;
        String strOptString$default2;
        String pageId2;
        final long jLongValue;
        String btm;
        String pageId3;
        String btm2;
        BcmParams unit;
        String btm3;
        BcmParams page;
        BcmParams unit2;
        List<BcmRawChain.Item> list2;
        boolean z2 = false;
        if (bcmRawChain != null && (list2 = bcmRawChain.getList()) != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        String str = "";
        String strOptString$default3 = null;
        if (i >= size) {
            ALogger.INSTANCE.btm("EcomBcmTracker_TypeTracker_getBstGroupType", false, new Function0<String>() { // from class: com.bytedance.android.ecom.bcm.track.impl.type.TypeTracker$getBstGroupTypeInner$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("index ");
                    sb.append(i);
                    return StringBuilderCache.release(sb);
                }
            });
            return new Pair(LJFF(null), "");
        }
        if (bcmRawChain != null && (list = bcmRawChain.getList()) != null && (item2 = list.get(i)) != null) {
            BcmRawChain.Item.Content content = item2.getContent();
            if (content != null && (unit2 = content.getUnit()) != null) {
                strOptString$default = BcmParams.optString$default(unit2, "bst_group_type", null, 2, null);
            } else {
                strOptString$default = null;
            }
            if (!TextUtils.isEmpty(strOptString$default)) {
                if (strOptString$default == null) {
                    Intrinsics.throwNpe();
                }
                return new Pair(strOptString$default, item2.getBtm());
            }
            BtmSetting btmSetting = BtmSetting.LIZLLL;
            if (btmSetting.LIZIZ().LIZJ().LJJIIZ() == 1) {
                pageId = BtmExtKt.getBtmABC0D0(item2.getBtm());
            } else {
                pageId = item2.getPageId();
            }
            if (CollectionsKt___CollectionsKt.contains(Setting.LIZ.LIZ().LJ(), pageId)) {
                return new Pair("live", item2.getBtm());
            }
            if (CollectionsKt___CollectionsKt.contains(Setting.LIZ.LIZ().LJIILL(), pageId)) {
                return new Pair(UGCMonitor.TYPE_VIDEO, item2.getBtm());
            }
            if (CollectionsKt___CollectionsKt.contains(Setting.LIZ.LIZ().LJFF(), pageId)) {
                String btm4 = item2.getBtm();
                if ((btm4 != null && StringsKt__StringsKt.contains$default((CharSequence) btm4, (CharSequence) ".c2627.", false, 2, (Object) null)) || ((btm3 = item2.getBtm()) != null && StringsKt__StringsKt.contains$default((CharSequence) btm3, (CharSequence) ".c9398.", false, 2, (Object) null))) {
                    return new Pair("live", item2.getBtm());
                }
                String btm5 = item2.getBtm();
                if (btm5 != null && StringsKt__StringsKt.contains$default((CharSequence) btm5, (CharSequence) ".c70244.", false, 2, (Object) null)) {
                    return new Pair(UGCMonitor.TYPE_VIDEO, item2.getBtm());
                }
                ALogger.INSTANCE.btm("EcomBcmTracker_TypeTracker_getBstGroupType", false, new Function0<String>() { // from class: com.bytedance.android.ecom.bcm.track.impl.type.TypeTracker$getBstGroupTypeInner$3
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Page show item:\n");
                        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(item2.LIZ()));
                        return StringBuilderCache.release(sb);
                    }
                });
                BcmRawChain.Item.Content content2 = item2.getContent();
                if (content2 != null && (page = content2.getPage()) != null) {
                    strOptString$default3 = BcmParams.optString$default(page, "room_id", null, 2, null);
                }
                if (!TextUtils.isEmpty(strOptString$default3)) {
                    return new Pair("live", item2.getBtm());
                }
                return new Pair(UGCMonitor.TYPE_VIDEO, item2.getBtm());
            }
            String strLJFF = LJFF(item2.getBtm());
            String btm6 = item2.getBtm();
            if (!TextUtils.isEmpty(btm6)) {
                if (btm6 == null) {
                    Intrinsics.throwNpe();
                }
                str = btm6;
            }
            Pair pair = new Pair(strLJFF, str);
            BcmRawChain.Item.Content content3 = item2.getContent();
            if (content3 != null && (unit = content3.getUnit()) != null) {
                strOptString$default2 = BcmParams.optString$default(unit, "need_back_tracking", null, 2, null);
            } else {
                strOptString$default2 = null;
            }
            if (!Intrinsics.areEqual(strOptString$default2, ProfileManager.VERSION) && !CollectionsKt___CollectionsKt.contains(Setting.LIZ.LIZ().LJIIL(), pageId) && !CollectionsKt___CollectionsKt.contains(Setting.LIZ.LIZ().LJI(), pageId) && !LJI(pageId) && !CollectionsKt___CollectionsKt.contains(Setting.LIZ.LIZ().LJIIJ(), pageId) && !CollectionsKt___CollectionsKt.contains(Setting.LIZ.LIZ().LJIIJJI(), pageId) && !CollectionsKt___CollectionsKt.contains(Setting.LIZ.LIZ().LJII(), pageId)) {
                return pair;
            }
            if (CollectionsKt___CollectionsKt.contains(Setting.LIZ.LIZ().LJI(), pageId) && i > 0) {
                if (btmSetting.LIZIZ().LIZJ().LJJIIZ() == 1) {
                    if (item != null) {
                        btm2 = item.getBtm();
                    } else {
                        btm2 = null;
                    }
                    pageId3 = BtmExtKt.getBtmABC0D0(btm2);
                } else if (item != null) {
                    pageId3 = item.getPageId();
                } else {
                    pageId3 = null;
                }
                if (!Intrinsics.areEqual(pageId3, "a1.b60327.c0.d0")) {
                    return pair;
                }
            }
            boolean zLJI = LJI(pageId);
            if (zLJI && z) {
                if (btmSetting.LIZIZ().LIZJ().LJJIIZ() == 1) {
                    if (item != null) {
                        btm = item.getBtm();
                    } else {
                        btm = null;
                    }
                    pageId2 = BtmExtKt.getBtmABC0D0(btm);
                } else if (item != null) {
                    pageId2 = item.getPageId();
                } else {
                    pageId2 = null;
                }
                if (LJI(pageId2)) {
                    BtmChainRecorder btmChainRecorderLIZJ = C2303321Ez1.LJFF.LIZJ();
                    String btmShowId = item2.getBtmShowId();
                    btmChainRecorderLIZJ.getClass();
                    if (btmShowId != null && btmShowId.length() != 0) {
                        Long l = btmChainRecorderLIZJ.LJII.get(btmShowId);
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                    } else {
                        jLongValue = -1;
                    }
                    String btm7 = item2.getBtm();
                    if (btm7 != null && StringsKt__StringsJVMKt.endsWith$default(btm7, "c0.d0", false, 2, null) && jLongValue < Setting.LIZ.LIZ().LJIIIZ()) {
                        ALogger.INSTANCE.btm("EcomBcmTracker_TypeTracker_getBstGroupType", false, new Function0<String>() { // from class: com.bytedance.android.ecom.bcm.track.impl.type.TypeTracker$getBstGroupTypeInner$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ String invoke() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("continuous click ");
                                sb.append(jLongValue);
                                return StringBuilderCache.release(sb);
                            }
                        });
                    }
                }
                return pair;
            }
            int i2 = i + 1;
            if (z || zLJI) {
                z2 = true;
            }
            return LJ(bcmRawChain, i2, z2, item2);
        }
        ALogger.INSTANCE.btm("EcomBcmTracker_TypeTracker_getBstGroupType", false, (TypeTracker$getBstGroupTypeInner$2) new Function0<String>() { // from class: com.bytedance.android.ecom.bcm.track.impl.type.TypeTracker$getBstGroupTypeInner$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                return "Bcm item is null";
            }
        });
        return new Pair(LJFF(null), "");
    }
}
