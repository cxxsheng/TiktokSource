package X;

import X.C332180CtR;
import X.C332210CtU;
import X.C337140D3l;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS57S0301000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CtR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332180CtR extends RecyclerView.Adapter<C332210CtU> {
    public final RecyclerView a;
    public final Context b;
    public final InterfaceC328280Cn9 c;
    public List<? extends ECUrlModel> d;
    public final HashMap<String, Disposable> e;
    public final Matrix f;
    public final BitmapFactory.Options g;
    public final Rect h;
    public final SparseArray<Bitmap> i;
    public final SparseArray<Bitmap> j;
    public int k;
    public boolean l;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<ECUrlModel> listLJIIIIZZ;
        if (this.d == null) {
            InterfaceC328280Cn9 interfaceC328280Cn9 = this.c;
            if (interfaceC328280Cn9 != null) {
                listLJIIIIZZ = interfaceC328280Cn9.LJIIIIZZ();
            } else {
                listLJIIIIZZ = null;
            }
            this.d = listLJIIIIZZ;
        }
        List<? extends ECUrlModel> list = this.d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final boolean LLLLL(int i) {
        List<ECUrlModel> listLJIIIIZZ = null;
        if (this.d == null) {
            InterfaceC328280Cn9 interfaceC328280Cn9 = this.c;
            if (interfaceC328280Cn9 != null) {
                listLJIIIIZZ = interfaceC328280Cn9.LJIIIIZZ();
            }
            this.d = listLJIIIIZZ;
        }
        List<? extends ECUrlModel> list = this.d;
        if (list != null && CollectionsKt___CollectionsKt.getOrNull(list, i) != null) {
            return true;
        }
        return false;
    }

    public final void LLLLIL(int i, Bitmap bitmap) {
        C332210CtU c332210CtU;
        if (bitmap == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.a.findViewHolderForAdapterPosition(i);
        if ((viewHolderFindViewHolderForAdapterPosition instanceof C332210CtU) && (c332210CtU = (C332210CtU) viewHolderFindViewHolderForAdapterPosition) != null) {
            ImageView imageView = c332210CtU.a;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
                return;
            }
            return;
        }
        notifyItemChanged(i);
    }

    public final boolean LLLLLIL(ECUrlModel eCUrlModel, int i) {
        InterfaceC330420Cqb interfaceC330420Cqb;
        AnchorV4HeadV2VO anchorV4HeadV2VORS;
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        HeaderMediaModel media;
        if (eCUrlModel == null) {
            return false;
        }
        InterfaceC328280Cn9 interfaceC328280Cn9 = this.c;
        if (!(interfaceC328280Cn9 instanceof InterfaceC330420Cqb) || (interfaceC330420Cqb = (InterfaceC330420Cqb) interfaceC328280Cn9) == null || (anchorV4HeadV2VORS = interfaceC330420Cqb.rS()) == null || (cells = anchorV4HeadV2VORS.getCells()) == null || (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, i)) == null || (media = headerContentModel.getMedia()) == null || media.getVideo() == null || C330340CqT.LIZ(interfaceC330420Cqb, i, Integer.valueOf(eCUrlModel.getWidth()), Integer.valueOf(eCUrlModel.getHeight()))) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C337140D3l.LIZLLL()) {
            ImageView imageView = new ImageView(parent.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(-1, -1));
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            FrameLayout frameLayout = new FrameLayout(parent.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            frameLayout.addView(imageView);
            C332210CtU c332210CtU = new C332210CtU(frameLayout);
            c332210CtU.a = imageView;
            return c332210CtU;
        }
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0cd2, parent, false);
        C332210CtU c332210CtU2 = new C332210CtU(viewInflate);
        c332210CtU2.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kjv);
        return c332210CtU2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        ImageView imageView;
        ECUrlModel eCUrlModel;
        ImageView imageView2;
        InterfaceC330420Cqb interfaceC330420Cqb;
        final C332210CtU holder = (C332210CtU) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final String strValueOf = String.valueOf(holder.hashCode());
        Disposable disposable = this.e.get(strValueOf);
        if (disposable != null) {
            disposable.dispose();
        }
        this.e.remove(strValueOf);
        InterfaceC328280Cn9 interfaceC328280Cn9 = this.c;
        Object orNull = null;
        if ((interfaceC328280Cn9 instanceof InterfaceC330420Cqb) && (interfaceC330420Cqb = (InterfaceC330420Cqb) interfaceC328280Cn9) != null && interfaceC330420Cqb.me() > 0) {
            boolean z = true;
            if (interfaceC330420Cqb.me() != 1 || i != 0) {
                z = false;
            }
            if (!z && !interfaceC330420Cqb.isExpanded() && i < interfaceC330420Cqb.me()) {
                int i2 = C330900CrN.LJIIJ;
                int iLIZ = C330990CrW.LIZ(((InterfaceC330420Cqb) this.c).getContext());
                if (iLIZ != holder.itemView.getLayoutParams().width) {
                    View itemView = holder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
                    layoutParams.width = iLIZ;
                    layoutParams.height = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParams);
                }
            } else if (holder.itemView.getWidth() != -1) {
                View itemView2 = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                ViewGroup.LayoutParams layoutParams2 = itemView2.getLayoutParams();
                layoutParams2.width = -1;
                layoutParams2.height = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView2, layoutParams2);
            }
        }
        if (!LLLLL(i)) {
            ImageView imageView3 = holder.a;
            if (imageView3 != null) {
                imageView3.setImageBitmap(null);
                return;
            }
            return;
        }
        if (this.l) {
            List<? extends ECUrlModel> list = this.d;
            if (list != null) {
                eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(list, i);
            } else {
                eCUrlModel = null;
            }
            if (LLLLLIL(eCUrlModel, i)) {
                Bitmap bitmap = this.i.get(i);
                if (bitmap == null || (imageView2 = holder.a) == null) {
                    return;
                }
                imageView2.setImageBitmap(bitmap);
                return;
            }
        }
        C337150D3m c337150D3m = C337140D3l.LIZ;
        if (PdpMessageOpt.LIZIZ.LJ()) {
            Bitmap bitmap2 = this.j.get(i);
            if (bitmap2 == null || (imageView = holder.a) == null) {
                return;
            }
            imageView.setImageBitmap(bitmap2);
            return;
        }
        List<? extends ECUrlModel> list2 = this.d;
        if (list2 != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(list2, i);
        }
        C1886380z4z.LJII.getClass();
        this.e.put(strValueOf, new C0OL7(orNull, C612440NtP.LIZ("HeadBottomView")).LIZJ(new Function1<File, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.headbottom.HeadBottomAdapter$onBindViewHolder$disposable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(File file) {
                File file2 = file;
                if (file2 != null) {
                    C332180CtR c332180CtR = this.this$0;
                    C332210CtU c332210CtU = holder;
                    int i3 = i;
                    String str = strValueOf;
                    if (C337140D3l.LIZLLL()) {
                        c332180CtR.getClass();
                        ThreadUtilKt.LIZIZ(new ALambdaS57S0301000_7(c332180CtR, file2, c332210CtU, i3, 3));
                        c332180CtR.e.remove(str);
                    } else if (file2.exists()) {
                        c332180CtR.LLLLJI(new FileInputStream(file2), c332210CtU, i3);
                        c332180CtR.e.remove(str);
                    }
                }
                return Unit.INSTANCE;
            }
        }));
    }

    public final boolean LLLLLILLIL(int i, int i2, int i3) {
        InterfaceC330420Cqb interfaceC330420Cqb;
        if (C335350CyY.LIZ()) {
            InterfaceC328280Cn9 interfaceC328280Cn9 = this.c;
            Boolean boolValueOf = null;
            if ((interfaceC328280Cn9 instanceof InterfaceC330420Cqb) && (interfaceC330420Cqb = (InterfaceC330420Cqb) interfaceC328280Cn9) != null) {
                boolValueOf = Boolean.valueOf(C330340CqT.LIZ(interfaceC330420Cqb, i, Integer.valueOf(i2), Integer.valueOf(i3)));
            }
            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return true;
            }
            return false;
        }
        InterfaceC328280Cn9 interfaceC328280Cn92 = this.c;
        if (interfaceC328280Cn92 != null && interfaceC328280Cn92.LJII() && i2 == i3) {
            return true;
        }
        return false;
    }

    public C332180CtR(RecyclerView recyclerView, Context ctx, InterfaceC328280Cn9 interfaceC328280Cn9) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = recyclerView;
        this.b = ctx;
        this.c = interfaceC328280Cn9;
        this.e = new HashMap<>();
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, -1.0f);
        this.f = matrix;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        this.g = options;
        this.h = new Rect();
        this.i = new SparseArray<>();
        this.j = new SparseArray<>();
        this.k = C357840Dtj.LIZIZ(12);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c4 A[Catch: Exception -> 0x00d7, TRY_ENTER, TryCatch #8 {Exception -> 0x00d7, blocks: (B:42:0x00cd, B:43:0x00d3, B:39:0x00c4, B:41:0x00c9), top: B:66:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c9 A[Catch: Exception -> 0x00d7, TryCatch #8 {Exception -> 0x00d7, blocks: (B:42:0x00cd, B:43:0x00d3, B:39:0x00c4, B:41:0x00c9), top: B:66:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e9 A[Catch: Exception -> 0x00f0, TryCatch #0 {Exception -> 0x00f0, blocks: (B:54:0x00e4, B:56:0x00e9, B:57:0x00ec), top: B:62:0x00e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLJI(java.io.InputStream r18, final X.C332210CtU r19, int r20) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C332180CtR.LLLLJI(java.io.InputStream, X.0CtU, int):void");
    }
}
