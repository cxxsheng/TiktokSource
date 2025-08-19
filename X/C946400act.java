package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.Part;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0act, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946400act {
    public static final ConstraintLayout LIZ(Iterable iterable, final Context context, Function3 configProvider) {
        View view;
        int iGenerateViewId;
        int iIntValue;
        int iIntValue2;
        Object objCreateFailure;
        Object objCreateFailure2;
        String str;
        List<String> urls;
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        ConstraintLayout constraintLayout = new ConstraintLayout(context);
        int iGenerateViewId2 = View.generateViewId();
        int id = 0;
        int i = 0;
        for (Object obj : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final Part part = (Part) obj;
            ConstraintSet constraintSet = new ConstraintSet();
            C923050a1E config = (C923050a1E) configProvider.invoke(part, Integer.valueOf(i), iterable);
            Intrinsics.checkNotNullParameter(part, "<this>");
            Intrinsics.checkNotNullParameter(config, "config");
            Integer partType = part.getPartType();
            if (partType != null && partType.intValue() == 0) {
                final TextView textView = new TextView(context);
                StringBuilder sb = new StringBuilder();
                sb.append(part.getText());
                StringBuilder sb2 = new StringBuilder();
                Integer interval = part.getInterval();
                if (interval != null) {
                    iIntValue = interval.intValue();
                } else {
                    iIntValue = 0;
                }
                for (int i3 = 0; i3 < iIntValue; i3++) {
                    sb2.append(' ');
                }
                sb.append(sb2.toString());
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                textView.setText(string);
                Integer fontSize = part.getFontSize();
                if (fontSize != null) {
                    iIntValue2 = fontSize.intValue();
                } else {
                    iIntValue2 = 0;
                }
                textView.setTextSize(iIntValue2);
                try {
                    String fontColor = part.getFontColor();
                    if (fontColor == null) {
                        fontColor = "#ffffff";
                    }
                    objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(fontColor));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.w.ext8.ut.par26", "ren", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = -1;
                }
                textView.setTextColor(((Number) objCreateFailure).intValue());
                textView.setSingleLine();
                if (config.LIZ) {
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                String backgroundColor = part.getBackgroundColor();
                if (backgroundColor != null) {
                    try {
                        objCreateFailure2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor));
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.w.ext8.ut.par26", "ren", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                        objCreateFailure2 = null;
                    }
                    Integer num = (Integer) objCreateFailure2;
                    if (num != null) {
                        int iIntValue3 = num.intValue();
                        ShapeDrawable shapeDrawable = new ShapeDrawable();
                        shapeDrawable.getPaint().setColor(iIntValue3);
                        float[] fArr = new float[8];
                        for (int i4 = 0; i4 < 8; i4++) {
                            fArr[i4] = config.LIZJ;
                        }
                        shapeDrawable.setShape(new RoundRectShape(fArr, null, null));
                        textView.setBackground(shapeDrawable);
                        Rect rect = config.LIZIZ;
                        if (rect != null) {
                            textView.setPadding(rect.left, rect.top, rect.right, rect.bottom);
                        }
                    }
                }
                ImageModel leftImage = part.getLeftImage();
                if (leftImage != null && (urls = leftImage.getUrls()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
                } else {
                    str = null;
                }
                textView.setCompoundDrawablePadding(config.LIZLLL);
                Fresco.getImagePipeline().fetchDecodedImage(ImageRequest.fromUri(str), null).subscribe(new BaseBitmapDataSubscriber() { // from class: X.0aF0
                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    }

                    @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                    public final void onNewResultImpl(Bitmap bitmap) {
                        int iIntValue4;
                        if (bitmap == null) {
                            return;
                        }
                        Resources resources = context.getResources();
                        Integer fontSize2 = part.getFontSize();
                        if (fontSize2 != null) {
                            iIntValue4 = fontSize2.intValue();
                        } else {
                            iIntValue4 = 0;
                        }
                        int iLIZIZ = C915890Zpg.LIZIZ(iIntValue4);
                        TextView textView2 = textView;
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap));
                        bitmapDrawable.setBounds(0, 0, iLIZIZ, iLIZIZ);
                        textView2.setCompoundDrawables(bitmapDrawable, null, null, null);
                    }
                }, UiThreadImmediateExecutorService.getInstance());
                view = textView;
            } else {
                view = new View(context);
            }
            if (i == 0) {
                iGenerateViewId = iGenerateViewId2;
            } else {
                iGenerateViewId = View.generateViewId();
            }
            view.setId(iGenerateViewId);
            SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.feed.widget.extendarea.utils.PartsRenderUtilsKt.render()");
            constraintLayout.addView(view);
            constraintSet.clone(constraintLayout);
            constraintSet.connect(view.getId(), 6, id, 7);
            constraintSet.connect(id, 7, view.getId(), 6);
            if (config.LIZ) {
                constraintSet.constrainWidth(view.getId(), 0);
                constraintSet.constrainDefaultWidth(view.getId(), 1);
            } else {
                constraintSet.constrainWidth(view.getId(), -2);
            }
            constraintSet.setHorizontalBias(view.getId(), 0.0f);
            constraintSet.setHorizontalChainStyle(view.getId(), 2);
            constraintSet.LIZLLL(view.getId(), 0);
            constraintSet.applyTo(constraintLayout);
            id = view.getId();
            i = i2;
        }
        ConstraintSet constraintSet2 = new ConstraintSet();
        constraintSet2.clone(constraintLayout);
        constraintSet2.connect(iGenerateViewId2, 6, 0, 6);
        constraintSet2.connect(id, 7, 0, 7);
        constraintSet2.applyTo(constraintLayout);
        return constraintLayout;
    }
}
