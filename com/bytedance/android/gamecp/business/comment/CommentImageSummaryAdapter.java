package com.bytedance.android.gamecp.business.comment;

import X.C0WPO;
import X.C1HDR;
import X.InterfaceC1615750s2U;
import Y.ACListenerS2S0301000_4;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS2S0203000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CommentImageSummaryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public View b;
    public final LinkedList<ImageModel> c;
    public final ArrayList<String> d;
    public final Function1<? super Integer, ? extends C1HDR> e;
    public Function2<? super Integer, ? super Boolean, Unit> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    public CommentImageSummaryAdapter(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.a = mContext;
        this.c = new LinkedList<>();
        this.d = new ArrayList<>();
        this.f = (CommentImageSummaryAdapter$imageShowClickListener$1) new Function2<Integer, Boolean, Unit>() { // from class: com.bytedance.android.gamecp.business.comment.CommentImageSummaryAdapter$imageShowClickListener$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
                num.intValue();
                bool.booleanValue();
                return Unit.INSTANCE;
            }
        };
        this.e = new ALambdaS904S0100000_20(this, 7);
    }

    public final void setData(List<? extends ImageModel> list) {
        Integer numValueOf;
        String str;
        String str2;
        this.c.clear();
        this.d.clear();
        if (list != null) {
            this.c.addAll(list);
            Iterator<ImageModel> it = this.c.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                ImageModel next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                ImageModel imageModel = next;
                List<String> urls = imageModel.getUrls();
                if (urls != null) {
                    numValueOf = Integer.valueOf(urls.size());
                    if (numValueOf != null && numValueOf.intValue() == 0) {
                        this.d.add("empty url");
                    }
                } else {
                    numValueOf = null;
                }
                String str3 = "";
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    ArrayList<String> arrayList = this.d;
                    List<String> urls2 = imageModel.getUrls();
                    if (urls2 != null && (str2 = urls2.get(0)) != null) {
                        str3 = str2;
                    }
                    arrayList.add(str3);
                } else {
                    ArrayList<String> arrayList2 = this.d;
                    List<String> urls3 = imageModel.getUrls();
                    if (urls3 != null && (str = urls3.get(1)) != null) {
                        str3 = str;
                    }
                    arrayList2.add(str3);
                }
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1404, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View view = this.b;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
            view = null;
        }
        C0WPO c0wpo = new C0WPO(view);
        View view3 = this.b;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
            view3 = null;
        }
        c0wpo.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.qo2);
        View view4 = this.b;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
        } else {
            view2 = view4;
        }
        c0wpo.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.m9h);
        return c0wpo;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final C0WPO c0wpo = (C0WPO) holder;
        ImageModel imageModel = this.c.get(i);
        Intrinsics.checkNotNullExpressionValue(imageModel, "get(...)");
        ImageModel imageModel2 = imageModel;
        List<String> urls = imageModel2.getUrls();
        if (urls != null && urls.size() > 0) {
            List<String> urls2 = imageModel2.getUrls();
            if (urls2 == null || (str = urls2.get(0)) == null) {
                str = "";
            }
        } else {
            str = "empty url";
        }
        ImageView imageView = c0wpo.b;
        if (imageView != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(imageView);
        }
        int width = imageModel2.getWidth();
        int height = imageModel2.getHeight();
        int i2 = 1;
        if (width > height) {
            int i3 = width;
            while (i3 > 400) {
                i3 /= 2;
                i2 *= 2;
            }
        } else {
            int i4 = height;
            while (i4 > 400) {
                i4 /= 2;
                i2 *= 2;
            }
        }
        ALambdaS2S0203000_20 aLambdaS2S0203000_20 = new ALambdaS2S0203000_20(c0wpo, imageModel2, width, i2, height, 0);
        if (!TextUtils.equals(c0wpo.c, str)) {
            c0wpo.c = str;
            aLambdaS2S0203000_20.invoke(new InterfaceC1615750s2U() { // from class: X.08TA
                @Override // X.InterfaceC1615750s2U
                public final void onLoadStarted() {
                }

                @Override // X.InterfaceC1615750s2U
                public final void onLoadSuccess() {
                }

                @Override // X.InterfaceC1615750s2U
                public final void onLoadFailed() {
                    ImageView imageView2 = c0wpo.b;
                    if (imageView2 != null) {
                        UtilityKotlinExtentionsKt.LJIIJ(imageView2);
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0wpo.itemView, new ACListenerS2S0301000_4(i, c0wpo, aLambdaS2S0203000_20, this, 1));
    }
}
