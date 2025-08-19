package X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService;
import com.ss.android.ugc.aweme.pad_impl.channel.long_video.PadLongVideoTabServiceImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IEu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384211IEu implements IPadLongVideoTabService {
    public static final C2384211IEu LIZIZ = new C2384211IEu();
    public final /* synthetic */ IPadLongVideoTabService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final void LIZ(int i, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ.LIZ(i, type);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final InterfaceC2202871B3i LIZIZ(int i, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LIZ.LIZIZ(i, type);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final InterfaceC1700550uFG LIZJ(Context context, Function2<Object, ? super Integer, Unit> onItemBindAction, Function2<Object, ? super Integer, Unit> onItemClickAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onItemBindAction, "onItemBindAction");
        Intrinsics.checkNotNullParameter(onItemClickAction, "onItemClickAction");
        return this.LIZ.LIZJ(context, onItemBindAction, onItemClickAction);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final InterfaceC1700550uFG LIZLLL(Context context, Function2<Object, ? super Integer, Unit> onItemBindAction, Function2<Object, ? super Integer, Unit> onItemClickAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onItemBindAction, "onItemBindAction");
        Intrinsics.checkNotNullParameter(onItemClickAction, "onItemClickAction");
        return this.LIZ.LIZLLL(context, onItemBindAction, onItemClickAction);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final int LJFF(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LIZ.LJFF(type);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final InterfaceC1700550uFG LJI(Context context, Function2<Object, ? super Integer, Unit> onItemBindAction, Function2<Object, ? super Integer, Unit> onItemClickAction, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onItemBindAction, "onItemBindAction");
        Intrinsics.checkNotNullParameter(onItemClickAction, "onItemClickAction");
        return this.LIZ.LJI(context, onItemBindAction, onItemClickAction, z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final boolean LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final void LJIIIIZZ(Context context, String tabId, String refreshType, Map params) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        this.LIZ.LJIIIIZZ(context, tabId, refreshType, params);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final boolean LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final boolean LJIIJ(Context context) {
        return this.LIZ.LJIIJ(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final void LJIIJJI() {
        this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final RecyclerView.LayoutManager LJIIL(Context context, C1B7H spanLookup, C19249110Cg breakGridInfo) {
        Intrinsics.checkNotNullParameter(spanLookup, "spanLookup");
        Intrinsics.checkNotNullParameter(breakGridInfo, "breakGridInfo");
        return this.LIZ.LJIIL(context, spanLookup, breakGridInfo);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final <T> void LJIILIIL(float f, ArrayList<T> dataList, boolean z, String channelType) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        this.LIZ.LJIILIIL(f, dataList, z, channelType);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final void LJIILJJIL(int i) {
        this.LIZ.LJIILJJIL(i);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final void LJIILL(int i) {
        this.LIZ.LJIILL(i);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final String LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final List<Aweme> LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final RecyclerView.LayoutManager LJIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIJ(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final boolean LJIJI() {
        return this.LIZ.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final int LJIJJ() {
        return this.LIZ.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final void LJIJJLI(C14IH dataHelper) {
        Intrinsics.checkNotNullParameter(dataHelper, "dataHelper");
        this.LIZ.LJIJJLI(dataHelper);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final void LJIL(List list, boolean z) {
        this.LIZ.LJIL(list, z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final String LJJ() {
        return this.LIZ.LJJ();
    }

    public C2384211IEu() {
        IPadLongVideoTabService iPadLongVideoTabServiceLJJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadLongVideoTabService.class, false);
        if (serviceFromMap != null) {
            iPadLongVideoTabServiceLJJI = (IPadLongVideoTabService) serviceFromMap;
        } else {
            iPadLongVideoTabServiceLJJI = PadLongVideoTabServiceImpl.LJJI();
        }
        this.LIZ = iPadLongVideoTabServiceLJJI;
    }
}
