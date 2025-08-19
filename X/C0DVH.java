package X;

import Y.AConsumerS95S0100000_7;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.GalleryModel;
import com.bytedance.android.shopping.utils.CommentPagePreFetchPic;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPhotoDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS61S0201000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: X.0DVH, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DVH extends C343520DRz {
    public final Context g;
    public C0DVN h;
    public C0DRK i;

    public C0DVH(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = context;
    }

    @Override // X.C343520DRz, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Integer numValueOf;
        GalleryModel galleryModel;
        List<? extends GalleryModel> list = this.b;
        if (list != null && (galleryModel = list.get(i)) != null) {
            numValueOf = Integer.valueOf(galleryModel.getType());
        } else {
            numValueOf = null;
        }
        if (numValueOf == null || numValueOf.intValue() == 1) {
            return 1;
        }
        int i2 = 2;
        if (numValueOf.intValue() != 2) {
            i2 = 3;
            if (numValueOf.intValue() != 3) {
                if (numValueOf.intValue() != 10) {
                    return 1;
                }
                return 7;
            }
        }
        return i2;
    }

    @Override // X.C343520DRz, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder(i, (TransitionViewHolder) viewHolder);
    }

    @Override // X.C343520DRz, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return onCreateViewHolder(i, viewGroup);
    }

    @Override // X.C343520DRz
    /* renamed from: LLLLL */
    public final TransitionViewHolder onCreateViewHolder(int i, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 7) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View viewInflate = layoutInflaterFrom.inflate((XmlPullParser) PluginResourcesKt.pluginResources(context).getLayout(R.layout.__res_0x7f0d3465), parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new C0DVI(viewInflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d41, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0DSC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C343520DRz
    /* renamed from: LLLLJI */
    public final void onBindViewHolder(int i, TransitionViewHolder holder) throws Throwable {
        GalleryModel galleryModel;
        String absolutePath;
        AbstractDraweeController abstractDraweeControllerBuild;
        GalleryMediaModel galleryMediaModel;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends GalleryModel> list = this.b;
        if (list != null && (galleryModel = list.get(i)) != null) {
            String strSubstring = "";
            if (holder instanceof C0DSC) {
                if (CommentPagePreFetchPic.LIZ() && CommentPagePreFetchPic.LIZJ) {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    String thumbnail = null;
                    if ((galleryModel instanceof GalleryMediaModel) && (galleryMediaModel = (GalleryMediaModel) galleryModel) != null) {
                        thumbnail = galleryMediaModel.getThumbnail();
                    }
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setLowResImageRequest(ImageRequest.fromUri(thumbnail));
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                    pipelineDraweeControllerBuilder.setUri(((GalleryMediaModel) galleryModel).getUrl());
                    pipelineDraweeControllerBuilder.setOldController(((C0DSC) holder).a.getController());
                    abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
                    Intrinsics.checkNotNull(abstractDraweeControllerBuild);
                } else {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setUri(((GalleryMediaModel) galleryModel).getUrl());
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(true);
                    abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build();
                    Intrinsics.checkNotNull(abstractDraweeControllerBuild);
                }
                C0DSC c0dsc = (C0DSC) holder;
                GalleryMediaModel galleryMediaModel2 = (GalleryMediaModel) galleryModel;
                c0dsc.c = galleryMediaModel2.getUrl();
                c0dsc.a.setController(abstractDraweeControllerBuild);
                if (galleryMediaModel2.getPlaceHolderDrawable() != null) {
                    c0dsc.a.getHierarchy().setImage(galleryMediaModel2.getPlaceHolderDrawable(), 1.0f, true);
                    c0dsc.a.requestLayout();
                }
                if (AccessibilityUtil.INSTANCE.isAccessibilityEnabled()) {
                    c0dsc.a.setImportantForAccessibility(1);
                    TransitionPhotoDraweeView transitionPhotoDraweeView = c0dsc.a;
                    int i2 = this.a;
                    if (i2 != 1) {
                        if (i2 == 2) {
                            strSubstring = C333640Cvn.LIZLLL(R.string.__res_0x7f118280, Integer.valueOf(LLLLIL(i)));
                        }
                    } else {
                        strSubstring = C333640Cvn.LIZLLL(R.string.__res_0x7f118284, Integer.valueOf(LLLLIL(i)));
                    }
                    transitionPhotoDraweeView.setContentDescription(strSubstring);
                    if (galleryMediaModel2.getType() == 1) {
                        C0D3L c0d3l = C0D3L.LIZ;
                        ArrayList arrayList = new ArrayList();
                        String url = galleryMediaModel2.getUrl();
                        if (url != null) {
                            arrayList.add(url);
                        }
                        c0d3l.getClass();
                        C0D3L.LIZ(arrayList).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS61S0201000_7(holder, this, i, 0), 43), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(holder, 230), 43));
                    } else {
                        c0dsc.a.setContentDescription(galleryMediaModel2.getContentDescription());
                    }
                }
                C0DRK c0drk = this.i;
                if (c0drk != null) {
                    c0drk.setVisible(true);
                    return;
                }
                return;
            }
            if (holder instanceof C0DS1) {
                ((C0DS1) holder).h2((GalleryMediaModel) galleryModel);
                C0DRK c0drk2 = this.i;
                if (c0drk2 == null) {
                    return;
                }
                c0drk2.setVisible(true);
                return;
            }
            if (!(holder instanceof C0DVI)) {
                return;
            }
            final C0DVI c0dvi = (C0DVI) holder;
            Context context = this.g;
            GalleryMediaModel galleryMediaModel3 = (GalleryMediaModel) galleryModel;
            c0dvi.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(galleryMediaModel3, "galleryMediaModel");
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null && Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
                absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
                Intrinsics.checkNotNull(absolutePath);
            } else {
                absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath();
                Intrinsics.checkNotNull(absolutePath);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(absolutePath);
            sb.append("/shopping/anchor/largeimage/");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            String url2 = galleryMediaModel3.getUrl();
            if (url2 != null) {
                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) url2, "/", 0, false, 6, (Object) null);
                int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) url2, ".", 0, false, 6, (Object) null);
                if (iLastIndexOf$default != -1 && iLastIndexOf$default2 != -1) {
                    if (iLastIndexOf$default2 > iLastIndexOf$default) {
                        strSubstring = url2.substring(iLastIndexOf$default + 1, iLastIndexOf$default2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    } else {
                        strSubstring = url2.substring(iLastIndexOf$default + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                }
            }
            sb2.append(strSubstring);
            sb2.append('_');
            sb2.append(System.currentTimeMillis());
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(strRelease2);
            final String strRelease3 = StringBuilderCache.release(sb3);
            File file = new File(strRelease3);
            if (file.exists()) {
                c0dvi.b.setInputStream(new FileInputStream(file));
            } else {
                String url3 = galleryMediaModel3.getUrl();
                C0DVM c0dvm = new C0DVM() { // from class: X.0DVJ
                    @Override // X.C0DVM, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    }

                    @Override // X.C0DVM, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) throws Throwable {
                        c0dvi.b.setInputStream(new FileInputStream(new File(strRelease3)));
                    }
                };
                DownloadTask downloadTaskWith = BaseDownloader.with(context);
                downloadTaskWith.url(url3);
                downloadTaskWith.name(strRelease2);
                downloadTaskWith.savePath(strRelease);
                downloadTaskWith.mainThreadListener(c0dvm);
                downloadTaskWith.download();
            }
            c0dvi.b.setLargeImageMoveListener(new C0DVV() { // from class: X.0DVK
                @Override // X.C0DVV
                public final void LIZ() {
                    C0DVN c0dvn = c0dvi.a;
                    if (c0dvn != null) {
                        c0dvn.LIZ();
                    }
                }

                @Override // X.C0DVV
                public final void onMoveEnd() {
                    C0DVN c0dvn = c0dvi.a;
                    if (c0dvn != null) {
                        c0dvn.onMoveEnd();
                    }
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c0dvi.b, new View.OnTouchListener() { // from class: X.0DVQ
                public long a;
                public float b;
                public float c;
                public float d;
                public float e;

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    C0DVN c0dvn;
                    if (motionEvent != null) {
                        C0DVI c0dvi2 = c0dvi;
                        c0dvi2.b.getParent().requestDisallowInterceptTouchEvent(true);
                        C0DVR mDetector = c0dvi2.b.getMDetector();
                        mDetector.getClass();
                        if (!mDetector.LIZ) {
                            int action = motionEvent.getAction() & 255;
                            if (action != 0) {
                                if (action == 2) {
                                    mDetector.LIZJ.LIZJ(mDetector);
                                    mDetector.LIZ = true;
                                }
                            } else {
                                MotionEvent motionEvent2 = mDetector.LIZIZ;
                                if (motionEvent2 != null) {
                                    motionEvent2.recycle();
                                }
                                mDetector.LIZIZ = null;
                                mDetector.LIZ = false;
                                mDetector.LIZIZ = MotionEvent.obtain(motionEvent);
                                mDetector.LIZIZ(motionEvent);
                            }
                        } else {
                            int action2 = motionEvent.getAction() & 255;
                            if (action2 != 1) {
                                if (action2 == 2) {
                                    mDetector.LIZIZ(motionEvent);
                                    mDetector.LIZJ.LIZ(mDetector);
                                    MotionEvent motionEvent3 = mDetector.LIZIZ;
                                    if (motionEvent3 != null) {
                                        motionEvent3.recycle();
                                    }
                                    mDetector.LIZIZ = MotionEvent.obtain(motionEvent);
                                }
                            } else {
                                mDetector.LIZJ.LIZIZ(mDetector);
                                MotionEvent motionEvent4 = mDetector.LIZIZ;
                                if (motionEvent4 != null) {
                                    motionEvent4.recycle();
                                }
                                mDetector.LIZIZ = null;
                                mDetector.LIZ = false;
                            }
                        }
                        int action3 = motionEvent.getAction();
                        if (action3 != 0) {
                            if (action3 != 1) {
                                if (action3 == 2) {
                                    this.d += Math.abs(motionEvent.getX() - this.b);
                                    this.e += Math.abs(motionEvent.getY() - this.c);
                                    this.b = motionEvent.getX();
                                    this.c = motionEvent.getY();
                                }
                            } else if (System.currentTimeMillis() - this.a < 150 && ((this.d < 20.0f || this.e < 20.0f) && (c0dvn = c0dvi2.a) != null)) {
                                c0dvn.LIZIZ();
                                return true;
                            }
                        } else {
                            this.b = motionEvent.getX();
                            this.c = motionEvent.getY();
                            this.d = 0.0f;
                            this.e = 0.0f;
                            this.a = System.currentTimeMillis();
                            return true;
                        }
                    }
                    return true;
                }
            });
            c0dvi.a = new C0DVN() { // from class: X.0DVL
                @Override // X.C0DVN
                public final void LIZ() {
                    C0DVN c0dvn = this.LIZ.h;
                    if (c0dvn != null) {
                        c0dvn.LIZ();
                    }
                }

                @Override // X.C0DVN
                public final void LIZIZ() {
                    C0DVN c0dvn = this.LIZ.h;
                    if (c0dvn != null) {
                        c0dvn.LIZIZ();
                    }
                }

                @Override // X.C0DVN
                public final void onMoveEnd() {
                    C0DVN c0dvn = this.LIZ.h;
                    if (c0dvn != null) {
                        c0dvn.onMoveEnd();
                    }
                }
            };
            C0DRK c0drk3 = this.i;
            if (c0drk3 == null) {
                return;
            }
            c0drk3.setVisible(false);
        }
    }
}
