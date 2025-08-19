package com.bytedance.android.ecom.bcm.track.impl.mall;

import X.AbstractC2303671Eza;
import X.C0O6O;
import X.C0O6P;
import X.C0O6Q;
import X.C2303641EzX;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import com.bytedance.android.ecom.bcm.track.impl.util.ChainUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public class VideoGuideMall extends AbstractC2303671Eza implements C0O6P {
    public final int[][] LIZ = {new int[]{0, 1, 2, 0, 0, 0}, new int[]{0, 1, 2, 3, 0, 5}, new int[]{0, 1, 2, 3, 0, 0}, new int[]{3, 3, 3, 3, 3, 3}, new int[]{0, 1, 2, 3, 0, 0}, new int[]{0, 1, 2, 3, 4, 0}};
    public String LIZIZ = "";
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((VideoGuideMall$feed2shopping$2) new Function0<Regex>() { // from class: com.bytedance.android.ecom.bcm.track.impl.mall.VideoGuideMall$feed2shopping$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Regex invoke() {
            return new Regex("(.*?)a1\\.b1923\\.c[^.]*?\\.d[^,]*?,a.*");
        }
    });

    @Override // X.C0O6P
    public final int LIZIZ() {
        return 3;
    }

    @Override // X.C0O6P
    public final int[][] LIZLLL() {
        return this.LIZ;
    }

    static {
        new Object() { // from class: X.0NCK
        };
    }

    public List<String> LJFF() {
        return CollectionsKt__CollectionsJVMKt.listOf("video_guide_mall");
    }

    public static C0O6Q LJI(C0O6Q... c0o6qArr) {
        int i;
        C0O6Q c0o6q = new C0O6Q(null, -1);
        if (c0o6qArr.length == 0) {
            return c0o6q;
        }
        for (C0O6Q c0o6q2 : c0o6qArr) {
            int i2 = c0o6q.LIZIZ;
            if (i2 < 0 || ((i = c0o6q2.LIZIZ) > 0 && i2 > i)) {
                c0o6q = c0o6q2;
            }
        }
        return c0o6q;
    }

    @Override // X.C0O6P
    public final int LIZJ(BcmRawChain.Item item) {
        String pageId;
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIIZ() == 1) {
            pageId = BtmExtKt.getBtmABC0D0(item.getBtm());
        } else {
            pageId = item.getPageId();
        }
        if (pageId == null) {
            return 0;
        }
        switch (pageId.hashCode()) {
            case -1524812830:
                if (pageId.equals("a1.b1693.c0.d0")) {
                    return 1;
                }
                return 0;
            case -734954114:
                if (!pageId.equals("a1.b7365.c0.d0")) {
                    return 0;
                }
                return 5;
            case -436516321:
                if (!pageId.equals("a1128.b7947.c0.d0")) {
                    return 0;
                }
                ChainUtils.LIZ.getClass();
                if (!ChainUtils.LJFF(item) && !ChainUtils.LJI(item)) {
                    return 0;
                }
                return 3;
            case 524061282:
                if (!pageId.equals("a1.b6269.c0.d0")) {
                    return 0;
                }
                return 2;
            case 531109283:
                if (!pageId.equals("a1128.b0438.c0.d0")) {
                    return 0;
                }
                ChainUtils.LIZ.getClass();
                if (!ChainUtils.LJFF(item) && !ChainUtils.LJI(item)) {
                    return 0;
                }
                return 3;
            case 700034267:
                if (!pageId.equals("a1128.b3565.c0.d0")) {
                    return 0;
                }
                return 4;
            case 747771606:
                if (!pageId.equals("a1128.b8477.c0.d0")) {
                    return 0;
                }
                ChainUtils.LIZ.getClass();
                if (!ChainUtils.LJFF(item) && !ChainUtils.LJI(item)) {
                    return 0;
                }
                return 3;
            case 1314723808:
                if (pageId.equals("a1.b6388.c0.d0")) {
                    return 1;
                }
                return 0;
            default:
                return 0;
        }
    }

    public final C0O6Q LJ(BcmRawChain bcmRawChain, String str) {
        C0O6Q c0o6q = new C0O6Q(null, -1);
        try {
            MatchResult matchResultMatchEntire = ((Regex) this.LIZJ.getValue()).matchEntire(str);
            if (matchResultMatchEntire != null) {
                String str2 = matchResultMatchEntire.getGroupValues().get(1);
                if (!StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "a1.b6388", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "a1.b1693", false, 2, (Object) null)) {
                    int size = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).size();
                    return new C0O6Q(bcmRawChain.getList().get(size - 1), size);
                }
            }
            return c0o6q;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.eco.bc.tr.im.ma.VideoGuideMall", "feedGuide2Mall", "java/lang/Exception", ProfileManager.VERSION);
            return c0o6q;
        }
    }

    @Override // X.AbstractC2303671Eza, X.InterfaceC2303681Ezb
    public void LIZ(IBtmModel iBtmModel, C2303641EzX c2303641EzX, AppendScene appendScene) {
        BcmParams page;
        if (Setting.LIZ.LJIILLIIL().LIZ() != 1) {
            return;
        }
        ChainUtils chainUtils = ChainUtils.LIZ;
        List<String> listLJFF = LJFF();
        chainUtils.getClass();
        BcmRawChain bcmRawChainLIZ = ChainUtils.LIZ(iBtmModel, listLJFF, 20);
        if (bcmRawChainLIZ != null && bcmRawChainLIZ.getList().size() != 0) {
            this.LIZIZ = ChainUtils.LJ(bcmRawChainLIZ);
            try {
                C0O6Q c0o6qLJI = LJI(C0O6O.LIZ(this, bcmRawChainLIZ.getList()), LJ(bcmRawChainLIZ, this.LIZIZ));
                if (c0o6qLJI.LIZ != null) {
                    BcmParams bcmParams = new BcmParams();
                    BcmRawChain.Item.Content content = c0o6qLJI.LIZ.getContent();
                    BcmParams unit = null;
                    if (content != null) {
                        page = content.getPage();
                    } else {
                        page = null;
                    }
                    bcmParams.merge(page);
                    BcmRawChain.Item.Content content2 = c0o6qLJI.LIZ.getContent();
                    if (content2 != null) {
                        unit = content2.getUnit();
                    }
                    bcmParams.merge(unit);
                    if (!bcmParams.toMap().isEmpty()) {
                        c2303641EzX.LIZIZ(bcmParams.toJSONObject().putOpt("chain_length", Integer.valueOf(c0o6qLJI.LIZIZ - 1)), "video_guide_mall");
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.bc.tr.im.ma.VideoGuideMall", "appendEntranceInfo", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
