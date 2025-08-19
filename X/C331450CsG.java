package X;

import android.content.Context;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.shopping.anchorv4.helper.SlcTemplateViewHelper;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderPendantModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderSliceModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.pendant.PendantType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331450CsG implements InterfaceC331480CsJ<HeaderSliceModel> {
    public final InterfaceC330420Cqb a;
    public HeaderSliceModel b;
    public SlcTemplateViewInfo c;
    public SlcTemplateViewHelper d;

    @Override // X.InterfaceC331480CsJ
    public final void LIZLLL(boolean z) {
    }

    @Override // X.InterfaceC331480CsJ
    public final void LJ(int i, boolean z) {
    }

    @Override // X.InterfaceC331480CsJ
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC331480CsJ
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC331480CsJ
    public final void onDestroy() {
    }

    @Override // X.InterfaceC331480CsJ
    public final void LJIILIIL() {
        LIZ();
    }

    public final void LIZ() {
        ISlice geckoSlice;
        SlcTemplateViewHelper slcTemplateViewHelper;
        Map<String, Object> sliceTemplateData = null;
        if (this.d != null) {
            HeaderSliceModel headerSliceModel = this.b;
            if (headerSliceModel != null && (geckoSlice = headerSliceModel.getGeckoSlice()) != null && (slcTemplateViewHelper = this.d) != null) {
                slcTemplateViewHelper.LIZIZ(geckoSlice, this.a.G5().LIZ(), null);
                return;
            }
            return;
        }
        SlcTemplateViewInfo slcTemplateViewInfo = this.c;
        HeaderSliceModel headerSliceModel2 = this.b;
        if (headerSliceModel2 != null) {
            sliceTemplateData = headerSliceModel2.getSliceTemplateData();
        }
        if (slcTemplateViewInfo == null || sliceTemplateData == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(sliceTemplateData);
        linkedHashMap.putAll(this.a.G5().LIZ());
        slcTemplateViewInfo.bindData(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("data", linkedHashMap)), this.a.getAnchorV4VM().c);
    }

    @Override // X.InterfaceC331480CsJ
    public final void onPageSelected(int i) {
        Lazy lazy = UIUtils.LIZ;
        UIUtils.LIZIZ().post(new Runnable() { // from class: X.0CsX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        });
    }

    @Override // X.InterfaceC331050Crc
    public final /* bridge */ /* synthetic */ void LJIIIZ(int i, Integer num, Object obj) {
    }

    public C331450CsG(Context context, InterfaceC330420Cqb headAbility, HeaderPendantModel pendantModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        Intrinsics.checkNotNullParameter(pendantModel, "pendantModel");
        this.a = headAbility;
        PendantType pendantType = PendantType.TYPE_NATIVE;
    }
}
