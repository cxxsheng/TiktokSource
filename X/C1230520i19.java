package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.detail_page_panel.api.DetailPagePanelApi;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedHeightConfigAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelFeedCountConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedChunkExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.utils.DPPC2FeedVideoCoverShrinkUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.0i19, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230520i19 extends DetailPagePanelFlow {
    public final Aweme L0;
    public final String P0;
    public final boolean V0;
    public final String b1;
    public final String g1;
    public final String p1;
    public final String u1;
    public final String v1;
    public final C1230540i1B x1;

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final /* bridge */ /* synthetic */ C554370Lhw ql1() {
        return ql1();
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow
    /* renamed from: Yl1 */
    public final FlowAwemeSet ql1() {
        if (DPPC2FeedChunkExp.LIZ()) {
            return new C407720Frz();
        }
        return super.ql1();
    }

    public final String cm1() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(CommonUtilsKt.LJIIZILJ(TuplesKt.to("enter_type", 1), TuplesKt.to("list_type", Integer.valueOf(this.V0 ? 1 : 0)), TuplesKt.to("related_from_item_aweme_type", Integer.valueOf(this.L0.getAwemeType()))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final String em1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            {\n                \"enter_from\":\"");
        sb.append(this.P0);
        sb.append("\",\n                \"is_from_preload\":\"");
        sb.append(this.f9843X);
        sb.append("\",\n                \"related_entry\":\"");
        sb.append(this.g1);
        sb.append("\"\n            }\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow
    public final Observable<FeedItemList> Zl1() {
        String aid;
        String aid2;
        C1230540i1B c1230540i1B;
        Lazy lazy = DetailPagePanelApi.LIZ;
        int iIntValue = ((Number) DetailPagePanelFeedCountConfig.LIZ.getValue()).intValue();
        int iDm1 = dm1();
        if (this.V0) {
            aid = this.b1;
        } else {
            aid = this.L0.getAid();
        }
        if (aid == null) {
            aid = "";
        }
        String str = null;
        if (this.V0) {
            aid2 = this.L0.getAid();
        } else {
            aid2 = null;
        }
        String str2 = this.v1;
        int i = this.W;
        this.W = i + 1;
        String strEm1 = em1();
        String strCm1 = cm1();
        long j = this.V;
        DPPC2FeedVideoCoverShrinkUtil.LIZJ.getClass();
        String strLIZJ = DPPC2FeedVideoCoverShrinkUtil.LIZJ();
        if (DPPC2FeedChunkExp.LIZ()) {
            c1230540i1B = this.x1;
        } else {
            c1230540i1B = null;
        }
        String str3 = this.p1;
        if (DppAIPanelExp.LIZLLL()) {
            str = this.u1;
        }
        return DetailPagePanelApi.LIZ(iIntValue, iDm1, aid, aid2, str2, i, strEm1, strCm1, j, strLIZJ, 2, false, c1230540i1B, str3, str);
    }

    public final int dm1() {
        if (this.V0) {
            return 2;
        }
        if (!Intrinsics.areEqual(this.g1, "pause_btn") && !Intrinsics.areEqual(this.g1, "bottom_panel")) {
            if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                return 10;
            }
            IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
            if (iFoldCommonServiceDelegate.isFoldDevice() && iFoldCommonServiceDelegate.getFoldStatus() == 3) {
                return 10;
            }
            Lazy lazy = DetailPagePanelC2FeedHeightConfigAB.LIZ;
            if (DetailPagePanelC2FeedHeightConfigAB.LIZ(this.L0) <= 0.6f) {
                return 2;
            }
            return 4;
        }
        return 6;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow
    public final Observable<FeedItemList> am1() {
        String aid;
        String aid2;
        JsonObject jsonObject;
        C962990b3e c962990b3e = DPPC2FeedChunkExp.LIZ;
        if (DPPC2FeedChunkExp.LIZIZ(this.p1) && (jsonObject = this.f9844Y) != null) {
            Lazy lazy = DetailPagePanelApi.LIZ;
            Intrinsics.checkNotNull(jsonObject);
            return ((DetailPagePanelApi.API) DetailPagePanelApi.LIZ.getValue()).queryFullChunkItem(jsonObject);
        }
        Lazy lazy2 = DetailPagePanelApi.LIZ;
        int iIntValue = ((Number) DetailPagePanelFeedCountConfig.LIZ.getValue()).intValue();
        int iDm1 = dm1();
        if (this.V0) {
            aid = this.b1;
        } else {
            aid = this.L0.getAid();
        }
        if (aid == null) {
            aid = "";
        }
        C1230540i1B c1230540i1B = null;
        if (this.V0) {
            aid2 = this.L0.getAid();
        } else {
            aid2 = null;
        }
        String str = this.v1;
        int i = this.W;
        this.W = i + 1;
        String strEm1 = em1();
        String strCm1 = cm1();
        DPPC2FeedVideoCoverShrinkUtil.LIZJ.getClass();
        String strLIZJ = DPPC2FeedVideoCoverShrinkUtil.LIZJ();
        if (DPPC2FeedChunkExp.LIZ()) {
            c1230540i1B = this.x1;
        }
        return DetailPagePanelApi.LIZ(iIntValue, iDm1, aid, aid2, str, i, strEm1, strCm1, 0L, strLIZJ, 1, true, c1230540i1B, this.p1, this.u1);
    }

    public /* synthetic */ C1230520i19(Aweme aweme, String str, boolean z, String str2) {
        this(aweme, str, z, str2, MiPushMessage.KEY_TITLE, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0i1B] */
    public C1230520i19(Aweme aweme, String enterFrom, boolean z, String str, String entryType, String str2, String str3) {
        super(aweme, z);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        this.L0 = aweme;
        this.P0 = enterFrom;
        this.V0 = z;
        this.b1 = str;
        this.g1 = entryType;
        this.p1 = str2;
        this.u1 = str3;
        String secAuthorUid = aweme.getSecAuthorUid();
        this.v1 = secAuthorUid == null ? "" : secAuthorUid;
        this.x1 = new InterfaceC1230530i1A() { // from class: X.0i1B
            @Override // X.InterfaceC1291400jbL
            public final void LIZIZ(Integer num, C1231910i3O chunkData) {
                int iIntValue = num.intValue();
                Intrinsics.checkNotNullParameter(chunkData, "chunkData");
                this.a.H.setValue(new C0MEF(Integer.valueOf(iIntValue), chunkData.LJ, chunkData.LIZ()));
            }
        };
    }
}
