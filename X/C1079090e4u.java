package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.PromotionProductCommentPhotoDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079090e4u extends BaseAdapter {
    public final List<AbstractC1079100e4v> a = new ArrayList();
    public InterfaceC1297504vi b;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return ((ArrayList) this.a).get(i);
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup parent) throws Throwable {
        C1297604vj c1297604vj;
        String url;
        String posterUrl;
        Intrinsics.checkNotNullParameter(parent, "parent");
        AbstractC1079100e4v abstractC1079100e4v = (AbstractC1079100e4v) ((ArrayList) this.a).get(i);
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d072e, parent, false);
            Intrinsics.checkNotNullExpressionValue(view, "inflate(...)");
            c1297604vj = new C1297604vj(view, abstractC1079100e4v, i, this.b);
        } else {
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.commentlist.adapter.CommentMediaAdapter.ViewHolder");
            c1297604vj = (C1297604vj) tag;
        }
        String url2 = null;
        if (abstractC1079100e4v.LIZIZ() == 1) {
            SimpleDraweeView simpleDraweeView = c1297604vj.LIZIZ;
            PromotionVideoInfo promotionVideoInfoLIZJ = abstractC1079100e4v.LIZJ();
            if (promotionVideoInfoLIZJ != null) {
                url2 = promotionVideoInfoLIZJ.getPosterUrl();
            }
            FrescoHelper.bindImage(simpleDraweeView, url2);
            c1297604vj.LIZJ.setVisibility(0);
        } else {
            SimpleDraweeView simpleDraweeView2 = c1297604vj.LIZIZ;
            PromotionProductCommentPhotoDTO promotionProductCommentPhotoDTOLIZ = abstractC1079100e4v.LIZ();
            if (promotionProductCommentPhotoDTOLIZ != null) {
                url2 = promotionProductCommentPhotoDTOLIZ.getUrl();
            }
            FrescoHelper.bindImage(simpleDraweeView2, url2);
            c1297604vj.LIZJ.setVisibility(8);
        }
        int i2 = i + 1;
        if (i2 < ((ArrayList) this.a).size()) {
            if (abstractC1079100e4v.LIZIZ() == 1) {
                PromotionVideoInfo promotionVideoInfoLIZJ2 = ((AbstractC1079100e4v) ((ArrayList) this.a).get(i2)).LIZJ();
                if (promotionVideoInfoLIZJ2 != null && (posterUrl = promotionVideoInfoLIZJ2.getPosterUrl()) != null) {
                    UrlModel urlModel = new UrlModel();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(posterUrl);
                    urlModel.setUrlList(arrayList);
                    FrescoHelper.LJIJ(urlModel, new InterfaceC916550Zqk() { // from class: X.0kRO
                        @Override // X.InterfaceC916550Zqk
                        public final void onFailure(Exception exc) {
                        }

                        @Override // X.InterfaceC916550Zqk
                        public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                            if (dataSource != null) {
                                dataSource.close();
                            }
                        }
                    });
                }
            } else {
                PromotionProductCommentPhotoDTO promotionProductCommentPhotoDTOLIZ2 = ((AbstractC1079100e4v) ((ArrayList) this.a).get(i2)).LIZ();
                if (promotionProductCommentPhotoDTOLIZ2 != null && (url = promotionProductCommentPhotoDTOLIZ2.getUrl()) != null) {
                    UrlModel urlModel2 = new UrlModel();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(url);
                    urlModel2.setUrlList(arrayList2);
                    FrescoHelper.LJIJ(urlModel2, new InterfaceC916550Zqk() { // from class: X.0kRO
                        @Override // X.InterfaceC916550Zqk
                        public final void onFailure(Exception exc) {
                        }

                        @Override // X.InterfaceC916550Zqk
                        public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                            if (dataSource != null) {
                                dataSource.close();
                            }
                        }
                    });
                    return view;
                }
            }
        }
        return view;
    }
}
