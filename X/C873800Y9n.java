package X;

import Y.ACListenerS16S0400000_24;
import Y.ACListenerS18S0200000_4;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.Size;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Y9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873800Y9n extends C0Y2V<InterfaceC863880Xnz> {
    public SmartImageView c;
    public Function1<? super String, Unit> d;

    @Override // X.C0Y2V
    public final void U() {
        this.c = (SmartImageView) getQuery().find(R.id.cover).viewNullable();
    }

    @Override // X.C0Y2V
    public final void T(QModel qModel) {
        Comment comment;
        UrlModel animateUrl;
        Fragment fragment;
        FragmentActivity activity;
        Pair pair;
        double dMin;
        InterfaceC863880Xnz interfaceC863880Xnz = (InterfaceC863880Xnz) qModel;
        SmartImageView smartImageView = this.c;
        if (smartImageView != null) {
            if (interfaceC863880Xnz != null && (comment = interfaceC863880Xnz.getComment()) != null) {
                List<CommentImageStruct> imageList = comment.getImageList();
                if (imageList != null) {
                    for (CommentImageStruct commentImageStruct : imageList) {
                        UrlModel mediumUrl = commentImageStruct.getMediumUrl();
                        if (mediumUrl != null || (mediumUrl = commentImageStruct.getCropUrl()) != null || (mediumUrl = commentImageStruct.getOriginUrl()) != null) {
                            pair = new Pair(mediumUrl, new ACListenerS18S0200000_4(commentImageStruct, this, 109));
                            break;
                        }
                    }
                }
                Emoji emoji = comment.getEmoji();
                if (emoji != null && (animateUrl = emoji.getAnimateUrl()) != null && (fragment = getQContext().getUiManager().getFragment()) != null && (activity = fragment.getActivity()) != null) {
                    pair = new Pair(animateUrl, new ACListenerS16S0400000_24(activity, emoji, comment, this, 3));
                    UrlModel urlModel = (UrlModel) pair.getFirst();
                    Integer width = urlModel.getWidth();
                    Integer height = urlModel.getHeight();
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 164, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    double dIntValue = height.intValue();
                    double d = iRoundToInt;
                    Intrinsics.checkNotNull(width);
                    double dIntValue2 = (dIntValue * d) / width.intValue();
                    if (width.intValue() > height.intValue()) {
                        dMin = Math.max(dIntValue2, d * 0.75d);
                    } else {
                        dMin = Math.min(dIntValue2, d / 0.75d);
                    }
                    Size size = new Size(iRoundToInt, (int) dMin);
                    smartImageView.setVisibility(0);
                    ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                    layoutParams.width = size.getWidth();
                    layoutParams.height = size.getHeight();
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                    lightenImageRequestBuilderLoad.callerId("ImagePresenter");
                    lightenImageRequestBuilderLoad.placeholder(R.color.__res_0x7f060040);
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.resize(size.getWidth(), size.getHeight());
                    lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0Y9o
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onRelease(Uri uri) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onStart(Uri uri, View view) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                            C1181120gjT.LIZJ("ImagePresenter", "onIntermediateImageFailed", th);
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view, Throwable th) {
                            C1181120gjT.LIZJ("ImagePresenter", "onFailed", th);
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, (View.OnClickListener) pair.getSecond());
                    return;
                }
            }
            smartImageView.setVisibility(8);
        }
    }
}
