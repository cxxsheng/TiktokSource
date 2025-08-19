package X;

import android.graphics.Bitmap;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creative.AISearchCoverLocalModel;
import com.ss.ugc.aweme.creative.AISearchCoverModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0GaT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422340GaT extends LogicComponent<InterfaceC422360GaV> implements InterfaceC680210QfQ, InterfaceC422360GaV {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680150QfK b;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.b.getValue(this, c[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C422340GaT.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    public C422340GaT(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
    }

    @Override // X.InterfaceC422360GaV
    public final void v10(String coverUrl, String str, String str2, Function2<? super String, ? super Exception, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        try {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(coverUrl);
            lightenImageRequestBuilderLoad.with(C2274291DtI.LJFF(this));
            lightenImageRequestBuilderLoad.callerId("AISearchCover");
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0GaS
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    AISearchCoverModel aiSearchCoverModel;
                    AISearchCoverModel aiSearchCoverModel2;
                    AISearchCoverLocalModel aiSearchCoverLocal;
                    AISearchCoverModel aiSearchCoverModel3;
                    AISearchCoverLocalModel aiSearchCoverLocal2;
                    AISearchCoverModel aiSearchCoverModel4;
                    AISearchCoverLocalModel aiSearchCoverLocal3;
                    AISearchCoverModel aiSearchCoverModel5;
                    long jCurrentTimeMillis = System.currentTimeMillis() - longRef.element;
                    StringBuilder sb = StringBuilderCache.get();
                    InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
                    String creationId = this.getCreationData().getEditContextModel().getCreationId();
                    if (creationId == null) {
                        creationId = C500380Jd3.LIZ();
                    }
                    sb.append(interfaceC753170TZoLJJIIJ.LJIIL(creationId));
                    sb.append("AISearchCover.png");
                    File fileLIZ = C1898770zOy.LIZ(StringBuilderCache.release(sb), false);
                    if (bitmap != null && C1120920fAN.LIZLLL(70, Bitmap.CompressFormat.PNG, bitmap, fileLIZ)) {
                        CoverImgModel coverImgModel = this.getCreationData().getPublishModel().getCoverImgModel();
                        if (coverImgModel != null && (aiSearchCoverModel5 = coverImgModel.getAiSearchCoverModel()) != null) {
                            aiSearchCoverModel5.setAiSearchCoverLocal(new AISearchCoverLocalModel(0, 0, null));
                        }
                        CoverImgModel coverImgModel2 = this.getCreationData().getPublishModel().getCoverImgModel();
                        if (coverImgModel2 != null && (aiSearchCoverModel4 = coverImgModel2.getAiSearchCoverModel()) != null && (aiSearchCoverLocal3 = aiSearchCoverModel4.getAiSearchCoverLocal()) != null) {
                            aiSearchCoverLocal3.setResPath(fileLIZ.getAbsolutePath());
                        }
                        CoverImgModel coverImgModel3 = this.getCreationData().getPublishModel().getCoverImgModel();
                        if (coverImgModel3 != null && (aiSearchCoverModel3 = coverImgModel3.getAiSearchCoverModel()) != null && (aiSearchCoverLocal2 = aiSearchCoverModel3.getAiSearchCoverLocal()) != null) {
                            aiSearchCoverLocal2.setWidth(Integer.valueOf(bitmap.getWidth()));
                        }
                        CoverImgModel coverImgModel4 = this.getCreationData().getPublishModel().getCoverImgModel();
                        if (coverImgModel4 != null && (aiSearchCoverModel2 = coverImgModel4.getAiSearchCoverModel()) != null && (aiSearchCoverLocal = aiSearchCoverModel2.getAiSearchCoverLocal()) != null) {
                            aiSearchCoverLocal.setHeight(Integer.valueOf(bitmap.getHeight()));
                        }
                        CoverImgModel coverImgModel5 = this.getCreationData().getPublishModel().getCoverImgModel();
                        if (coverImgModel5 != null && (aiSearchCoverModel = coverImgModel5.getAiSearchCoverModel()) != null) {
                            aiSearchCoverModel.setDownloadTime(Long.valueOf(jCurrentTimeMillis));
                        }
                    }
                }
            });
            if (StringExtKt.isNotNullOrEmpty(str) && StringExtKt.isNotNullOrEmpty(str2)) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) str);
                lightenImageRequestBuilderLoad2.with(C2274291DtI.LJFF(this));
                lightenImageRequestBuilderLoad2.callerId("AISearchCover");
                lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad2.loadBitmap(new DummyImageLoadListener() { // from class: X.0GaR
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        AISearchCoverModel aiSearchCoverModel;
                        AISearchCoverModel aiSearchCoverModel2;
                        AISearchCoverLocalModel aiSearchBackgroundLocal;
                        AISearchCoverModel aiSearchCoverModel3;
                        AISearchCoverLocalModel aiSearchBackgroundLocal2;
                        AISearchCoverModel aiSearchCoverModel4;
                        AISearchCoverLocalModel aiSearchBackgroundLocal3;
                        AISearchCoverModel aiSearchCoverModel5;
                        long jCurrentTimeMillis = System.currentTimeMillis() - longRef.element;
                        StringBuilder sb = StringBuilderCache.get();
                        InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
                        String creationId = this.getCreationData().getEditContextModel().getCreationId();
                        if (creationId == null) {
                            creationId = C500380Jd3.LIZ();
                        }
                        sb.append(interfaceC753170TZoLJJIIJ.LJIIL(creationId));
                        sb.append("AISearchCoverBackGround.png");
                        File fileLIZ = C1898770zOy.LIZ(StringBuilderCache.release(sb), false);
                        if (bitmap != null && C1120920fAN.LIZLLL(70, Bitmap.CompressFormat.PNG, bitmap, fileLIZ)) {
                            CoverImgModel coverImgModel = this.getCreationData().getPublishModel().getCoverImgModel();
                            if (coverImgModel != null && (aiSearchCoverModel5 = coverImgModel.getAiSearchCoverModel()) != null) {
                                aiSearchCoverModel5.setAiSearchBackgroundLocal(new AISearchCoverLocalModel(0, 0, null));
                            }
                            CoverImgModel coverImgModel2 = this.getCreationData().getPublishModel().getCoverImgModel();
                            if (coverImgModel2 != null && (aiSearchCoverModel4 = coverImgModel2.getAiSearchCoverModel()) != null && (aiSearchBackgroundLocal3 = aiSearchCoverModel4.getAiSearchBackgroundLocal()) != null) {
                                aiSearchBackgroundLocal3.setResPath(fileLIZ.getAbsolutePath());
                            }
                            CoverImgModel coverImgModel3 = this.getCreationData().getPublishModel().getCoverImgModel();
                            if (coverImgModel3 != null && (aiSearchCoverModel3 = coverImgModel3.getAiSearchCoverModel()) != null && (aiSearchBackgroundLocal2 = aiSearchCoverModel3.getAiSearchBackgroundLocal()) != null) {
                                aiSearchBackgroundLocal2.setWidth(Integer.valueOf(bitmap.getWidth()));
                            }
                            CoverImgModel coverImgModel4 = this.getCreationData().getPublishModel().getCoverImgModel();
                            if (coverImgModel4 != null && (aiSearchCoverModel2 = coverImgModel4.getAiSearchCoverModel()) != null && (aiSearchBackgroundLocal = aiSearchCoverModel2.getAiSearchBackgroundLocal()) != null) {
                                aiSearchBackgroundLocal.setHeight(Integer.valueOf(bitmap.getHeight()));
                            }
                            CoverImgModel coverImgModel5 = this.getCreationData().getPublishModel().getCoverImgModel();
                            if (coverImgModel5 != null && (aiSearchCoverModel = coverImgModel5.getAiSearchCoverModel()) != null) {
                                aiSearchCoverModel.setDownloadTime(Long.valueOf(jCurrentTimeMillis));
                            }
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.flo.AISearchCustomCoverPublishComponent", "downloadImageAsync", "java/lang/Exception", ProfileManager.VERSION);
            onComplete.invoke(null, e);
        }
    }
}
