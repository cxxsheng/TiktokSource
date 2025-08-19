package X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishThumbnailContainer;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0U3X, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U3X extends ItemTouchHelper.Callback {
    public boolean LIZJ;
    public boolean LIZLLL;
    public final /* synthetic */ ImagePublishThumbnailContainer LJ;
    public final /* synthetic */ Context LJFF;

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean isLongPressDragEnabled() {
        if (this.LJ.getAdapter().i == 1.0f) {
            return true;
        }
        return false;
    }

    public C0U3X(Context context, ImagePublishThumbnailContainer imagePublishThumbnailContainer) {
        this.LJ = imagePublishThumbnailContainer;
        this.LJFF = context;
        this.LIZLLL = imagePublishThumbnailContainer.r;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        int i;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (this.LJ.k) {
            i = 50;
        } else {
            i = 12;
        }
        return ItemTouchHelper.Callback.makeMovementFlags(i, 0);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void clearView(final RecyclerView recyclerView, final RecyclerView.ViewHolder viewHolder) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ImagePublishThumbnailContainer imagePublishThumbnailContainer = this.LJ;
        imagePublishThumbnailContainer.l = false;
        if (imagePublishThumbnailContainer.k && (frameLayout = imagePublishThumbnailContainer.y.LIZ.g) != null) {
            frameLayout.setVisibility(8);
        }
        viewHolder.itemView.setVisibility(0);
        ImagePublishThumbnailContainer imagePublishThumbnailContainer2 = this.LJ;
        FrameLayout frameLayout2 = imagePublishThumbnailContainer2.d;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout2, imagePublishThumbnailContainer2.f);
        }
        FrameLayout frameLayout3 = this.LJ.d;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(8);
        }
        InterfaceC770260U3h interfaceC770260U3h = this.LJ.e;
        if (interfaceC770260U3h != null) {
            interfaceC770260U3h.onHide();
        }
        super.clearView(recyclerView, viewHolder);
        final ImagePublishThumbnailContainer imagePublishThumbnailContainer3 = this.LJ;
        final Context context = this.LJFF;
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0U3Z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                Integer num;
                ImagePublishThumbnailContainer imagePublishThumbnailContainer4 = imagePublishThumbnailContainer3;
                if (imagePublishThumbnailContainer4.f12622m) {
                    imagePublishThumbnailContainer4.f12622m = false;
                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    if (adapter != null) {
                        adapter.notifyItemChanged(0);
                    }
                }
                C0U3X c0u3x = this;
                if (c0u3x.LIZJ) {
                    if (c0u3x.LIZLLL) {
                        Context context2 = context;
                        String string = imagePublishThumbnailContainer3.getResources().getString(R.string.__res_0x7f114dd1);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        ImagePublishThumbnailContainer imagePublishThumbnailContainer5 = imagePublishThumbnailContainer3;
                        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(Math.min(imagePublishThumbnailContainer5.p, imagePublishThumbnailContainer5.c.getItemCount()))}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        CreativeStyleToastFactory.LIZLLL(context2, str, CreativeStyleToastFactory.ToastScene.PUBLISH);
                        return;
                    }
                    return;
                }
                int adapterPosition = viewHolder.getAdapterPosition();
                RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyItemChanged(adapterPosition);
                }
                C0U3Y c0u3y = imagePublishThumbnailContainer3.c;
                RecyclerView.ViewHolder viewHolder2 = viewHolder;
                c0u3y.getClass();
                Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
                if (!(viewHolder2 instanceof C770250U3g) && (num = c0u3y.g) != null) {
                    int iIntValue = num.intValue();
                    c0u3y.g = null;
                    int adapterPosition2 = viewHolder2.getAdapterPosition();
                    C0TJO c0tjo = c0u3y.c;
                    if (c0tjo != null) {
                        c0tjo.LIZ(iIntValue, adapterPosition2);
                    }
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) throws Throwable {
        if (!(viewHolder instanceof C0U3T)) {
            return;
        }
        if (i != 0) {
            ImagePublishThumbnailContainer imagePublishThumbnailContainer = this.LJ;
            if (imagePublishThumbnailContainer.k) {
                C770300U3l c770300U3l = imagePublishThumbnailContainer.y;
                FrameLayout frameLayout = c770300U3l.LIZ.g;
                Intrinsics.checkNotNull(frameLayout);
                frameLayout.setVisibility(0);
                FrameLayout frameLayout2 = c770300U3l.LIZ.g;
                Intrinsics.checkNotNull(frameLayout2);
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id.s1__res_0x7f0a7d5f);
                FrameLayout frameLayout3 = c770300U3l.LIZ.g;
                Intrinsics.checkNotNull(frameLayout3);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.s2a);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0833df);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                if (textView != null) {
                    textView.setText(c770300U3l.LIZ.getResources().getText(R.string.__res_0x7f114dd2));
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.lim);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ImagePublishThumbnailContainer imagePublishThumbnailContainer2 = this.LJ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(imagePublishThumbnailContainer2.getContext()), R.layout.__res_0x7f0d0336, imagePublishThumbnailContainer2, false);
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lim);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lio).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lir).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams());
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilderNewInstance = GenericDraweeHierarchyBuilder.newInstance(imagePublishThumbnailContainer2.getContext().getResources());
            RoundingParams roundingParams = new RoundingParams();
            Context context = imagePublishThumbnailContainer2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            roundingParams.setCornersRadius(UIUtils.dip2Px(context, 8.0f));
            genericDraweeHierarchyBuilderNewInstance.setRoundingParams(roundingParams);
            simpleDraweeView.setHierarchy(genericDraweeHierarchyBuilderNewInstance.build());
            int i2 = imagePublishThumbnailContainer2.a;
            Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
            AVFrescoHelper.bindImage(simpleDraweeView, Uri.fromFile(new File((String) tag)).toString(), i2, i2);
            FrameLayout frameLayout4 = imagePublishThumbnailContainer2.d;
            if (frameLayout4 != null) {
                frameLayout4.setVisibility(0);
            }
            InterfaceC770260U3h interfaceC770260U3h = imagePublishThumbnailContainer2.e;
            if (interfaceC770260U3h != null) {
                interfaceC770260U3h.onShow();
            }
            FrameLayout frameLayout5 = imagePublishThumbnailContainer2.d;
            if (frameLayout5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout5, imagePublishThumbnailContainer2.f);
            }
            FrameLayout frameLayout6 = imagePublishThumbnailContainer2.d;
            if (frameLayout6 != null) {
                frameLayout6.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            imagePublishThumbnailContainer2.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if (i == 2) {
                this.LJ.f12622m = true;
            }
        }
        C0U3Y c0u3y = this.LJ.c;
        c0u3y.getClass();
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (!(viewHolder instanceof C770250U3g)) {
            c0u3y.g = Integer.valueOf(viewHolder.getAdapterPosition());
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(target, "target");
        if ((viewHolder instanceof C0U3T) && (target instanceof C0U3T)) {
            C0U3Y c0u3y = this.LJ.c;
            c0u3y.getClass();
            if (!(target instanceof C770250U3g)) {
                int adapterPosition = viewHolder.getAdapterPosition();
                int adapterPosition2 = target.getAdapterPosition();
                C0U3T c0u3t = (C0U3T) viewHolder;
                c0u3t.a.setVisibility(8);
                C0U3T c0u3t2 = (C0U3T) target;
                c0u3t2.a.setVisibility(8);
                c0u3t.c.setVisibility(8);
                c0u3t2.c.setVisibility(8);
                ((ArrayList) c0u3y.a).add(adapterPosition2, ((ArrayList) c0u3y.a).remove(adapterPosition));
                c0u3y.notifyItemMoved(adapterPosition, adapterPosition2);
                C0TJO c0tjo = c0u3y.c;
                if (c0tjo != null) {
                    c0tjo.LIZIZ(adapterPosition, adapterPosition2);
                    return true;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0178  */
    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChildDraw(android.graphics.Canvas r12, androidx.recyclerview.widget.RecyclerView r13, androidx.recyclerview.widget.RecyclerView.ViewHolder r14, float r15, float r16, int r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0U3X.onChildDraw(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder, float, float, int, boolean):void");
    }
}
