package X;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.view.PreviewProgressView;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.bytedance.android.live.soloktv.view.SoloKtvTemplatePreviewView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659870Pni extends RecyclerView.Adapter<C659930Pno> {
    public final List<C660770PpA> a;
    public final C653900Pe5 b;
    public final InterfaceC660060Po1 c;
    public int d;
    public Bitmap e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return UserPublishActiveness.INVALID_VALUE;
    }

    public final void LLLLIL(ViewPager2 viewPager2, int i) {
        View childAt;
        RecyclerView recyclerView;
        C659930Pno c659930Pno;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C659930Pno c659930Pno2;
        C653900Pe5 c653900Pe5;
        C653890Pe4 c653890Pe4LIZIZ;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = null;
        if (viewPager2 != null) {
            childAt = viewPager2.getChildAt(0);
        } else {
            childAt = null;
        }
        if (childAt instanceof RecyclerView) {
            recyclerView = (RecyclerView) childAt;
        } else {
            recyclerView = null;
        }
        C660770PpA c660770PpA = this.a.get(i % this.a.size());
        C653580PdZ.G.getClass();
        C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
        if (c653490PdQ != null && (c653900Pe5 = c653490PdQ.LIZ) != null && (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) != null) {
            c653890Pe4LIZIZ.LJIJJ(c660770PpA);
        }
        int i2 = this.d;
        if (i2 != i) {
            if (i2 >= 0) {
                if (recyclerView != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
                } else {
                    viewHolderFindViewHolderForAdapterPosition = null;
                }
                if ((viewHolderFindViewHolderForAdapterPosition instanceof C659930Pno) && (c659930Pno2 = (C659930Pno) viewHolderFindViewHolderForAdapterPosition) != null) {
                    c659930Pno2.h2(false);
                }
            }
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition2 = recyclerView.findViewHolderForAdapterPosition(i);
            }
            if ((viewHolderFindViewHolderForAdapterPosition2 instanceof C659930Pno) && (c659930Pno = (C659930Pno) viewHolderFindViewHolderForAdapterPosition2) != null) {
                c659930Pno.h2(true);
            }
            this.d = i;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4171, parent, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.leftMargin = 50;
        marginLayoutParams.rightMargin = 50;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, marginLayoutParams);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        C659930Pno c659930Pno = new C659930Pno(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        SoloKtvTemplatePreviewView soloKtvTemplatePreviewView = c659930Pno.a;
        if (soloKtvTemplatePreviewView != null) {
            soloKtvTemplatePreviewView.setPlayCallback(this.c);
        }
        SoloKtvTemplatePreviewView soloKtvTemplatePreviewView2 = c659930Pno.a;
        if (soloKtvTemplatePreviewView2 != null) {
            int iLJJI = (C1621630sBy.LJJI() - 100) - 300;
            float f = iLJJI * 1.7777778f;
            ViewGroup.LayoutParams layoutParams = soloKtvTemplatePreviewView2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iLJJI;
                layoutParams.height = (int) f;
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(soloKtvTemplatePreviewView2, layoutParams);
        }
        return c659930Pno;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        C659930Pno holder = (C659930Pno) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C660770PpA templateModel = this.a.get(i % this.a.size());
        C653900Pe5 data = this.b;
        Bitmap bitmap = this.e;
        holder.getClass();
        Intrinsics.checkNotNullParameter(templateModel, "templateModel");
        Intrinsics.checkNotNullParameter(data, "data");
        SoloKtvTemplatePreviewView soloKtvTemplatePreviewView = holder.a;
        if (soloKtvTemplatePreviewView != null) {
            soloKtvTemplatePreviewView.q = templateModel;
            soloKtvTemplatePreviewView.r = data;
            TextureView textureView = soloKtvTemplatePreviewView.b;
            if (textureView != null) {
                textureView.setVisibility(8);
            }
            soloKtvTemplatePreviewView.f6201t = bitmap;
            soloKtvTemplatePreviewView.LIZJ();
            long currentSingDuration = soloKtvTemplatePreviewView.getCurrentSingDuration();
            C653580PdZ.G.getClass();
            SegmentSelectResult segmentSelectResultBl1 = C652510Pbq.LIZ().bl1();
            if (segmentSelectResultBl1 != null && currentSingDuration > segmentSelectResultBl1.LIZIZ() - segmentSelectResultBl1.LIZLLL()) {
                currentSingDuration = segmentSelectResultBl1.LIZIZ() - segmentSelectResultBl1.LIZLLL();
            }
            PreviewProgressView previewProgressView = soloKtvTemplatePreviewView.c;
            if (previewProgressView != null) {
                previewProgressView.setProgressText(C658210Pl2.LIZIZ(currentSingDuration));
            }
            PreviewProgressView previewProgressView2 = soloKtvTemplatePreviewView.c;
            if (previewProgressView2 != null) {
                previewProgressView2.setDragProgressListener(new ALambdaS899S0100000_15(soloKtvTemplatePreviewView, 367));
            }
        }
        if (i == this.d) {
            z = true;
        } else {
            z = false;
        }
        holder.h2(z);
    }

    public C659870Pni(List<C660770PpA> templateList, C653900Pe5 data, InterfaceC660060Po1 playCallback) {
        Intrinsics.checkNotNullParameter(templateList, "templateList");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(playCallback, "playCallback");
        this.a = templateList;
        this.b = data;
        this.c = playCallback;
        this.d = -1;
    }
}
