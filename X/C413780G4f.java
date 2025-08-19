package X;

import Y.AConsumerS97S0100000_9;
import Y.AOSubscribeS762S0100000_9;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectPanelModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S1310000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G4f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413780G4f {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final EffectChannelResponse LIZJ = new EffectChannelResponse(null, null, null, null, new ArrayList(), new ArrayList(), new EffectPanelModel(null, null, new UrlModel(new ArrayList(), null, null, null), new ArrayList(), null, null), new ArrayList(), new ArrayList());
    public static final QueryInfoStickerResponse LIZLLL = new QueryInfoStickerResponse(null, null, 0);
    public static final EffectCategoryResponse LJ = new EffectCategoryResponse("", "", "", null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), "", new ArrayList(), false, null);

    public static final Exception LJIIIIZZ(ExceptionResult exceptionResult) {
        Exception runtimeException;
        String msg;
        if (exceptionResult == null || (runtimeException = exceptionResult.getException()) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed on fetch from effect platform, msg: ");
            Integer numValueOf = null;
            if (exceptionResult != null) {
                msg = exceptionResult.getMsg();
            } else {
                msg = null;
            }
            sb.append(msg);
            sb.append(", code: ");
            if (exceptionResult != null) {
                numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
            }
            sb.append(numValueOf);
            runtimeException = new RuntimeException(StringBuilderCache.release(sb));
        }
        return runtimeException;
    }

    public static final void LJFF(final IFetchEffectChannelListener listener, final C0GDR c0gdr, final String panel) {
        Intrinsics.checkNotNullParameter(c0gdr, "<this>");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJ(new IFetchEffectChannelListener() { // from class: X.0G3y
            public final /* synthetic */ boolean LIZLLL = false;

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                listener.onSuccess(effectChannelResponse);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                c0gdr.LJJJIL(listener, panel, true, this.LIZLLL);
            }
        }, c0gdr, panel);
    }

    public static final void LJ(final IFetchEffectChannelListener listener, final C0GDR c0gdr, final String panel) {
        Intrinsics.checkNotNullParameter(c0gdr, "<this>");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0GDR.Z2.getClass();
        c0gdr.LJJJZ(panel, null, 0, null, new ICheckChannelListener() { // from class: X.0G3D
            public final /* synthetic */ boolean LIZJ = false;

            @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
            public final void checkChannelFailed(ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                final C0GDR c0gdr2 = c0gdr;
                final String str = panel;
                final boolean z = this.LIZJ;
                final IFetchEffectChannelListener iFetchEffectChannelListener = listener;
                c0gdr2.LJJJIL(new IFetchEffectChannelListener() { // from class: X.0G3C
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                    public final void onFail(ExceptionResult e2) {
                        Intrinsics.checkNotNullParameter(e2, "e");
                        c0gdr2.LJJJIL(iFetchEffectChannelListener, str, false, z);
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                        EffectChannelResponse response = effectChannelResponse;
                        Intrinsics.checkNotNullParameter(response, "response");
                        if (response.getAllCategoryEffects().size() == 0) {
                            c0gdr2.LJJJIL(iFetchEffectChannelListener, str, false, z);
                            return;
                        }
                        iFetchEffectChannelListener.onSuccess(response);
                    }
                }, str, true, z);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
            public final void checkChannelSuccess(boolean z) {
                if (z) {
                    c0gdr.LJJJIL(listener, panel, false, this.LIZJ);
                    return;
                }
                final C0GDR c0gdr2 = c0gdr;
                final String str = panel;
                final boolean z2 = this.LIZJ;
                final IFetchEffectChannelListener iFetchEffectChannelListener = listener;
                c0gdr2.LJJJIL(new IFetchEffectChannelListener() { // from class: X.0G3B
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                    public final void onFail(ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        c0gdr2.LJJJIL(iFetchEffectChannelListener, str, false, z2);
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                        EffectChannelResponse response = effectChannelResponse;
                        Intrinsics.checkNotNullParameter(response, "response");
                        if (C413780G4f.LIZ) {
                            Observable.create(new AOSubscribeS762S0100000_9(response, 20)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS1S1310000_9(c0gdr2, str, z2, iFetchEffectChannelListener, response, 1), 106));
                            return;
                        }
                        if (response.getAllCategoryEffects().isEmpty()) {
                            c0gdr2.LJJJIL(iFetchEffectChannelListener, str, false, z2);
                            return;
                        }
                        iFetchEffectChannelListener.onSuccess(response);
                    }
                }, str, true, z2);
            }
        });
    }

    public static final void LIZIZ(final C0GDR c0gdr, final String panel, final String str, final int i, final int i2, final int i3, final String str2, final IFetchCategoryEffectListener listener) {
        Intrinsics.checkNotNullParameter(c0gdr, "<this>");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0GDR.Z2.getClass();
        c0gdr.LJJJZ(panel, str, 1, null, new ICheckChannelListener() { // from class: X.0G4h
            @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
            public final void checkChannelFailed(ExceptionResult exceptionResult) {
                C0GDR c0gdr2 = c0gdr;
                String str3 = panel;
                String str4 = str;
                C413780G4f.LIZ(i, i2, i3, listener, c0gdr2, str3, str4, str2, null, true);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
            public final void checkChannelSuccess(boolean z) {
                C413780G4f.LIZ(i, i2, i3, listener, c0gdr, panel, str, str2, null, !z);
            }
        });
    }

    public static final void LIZ(final int i, final int i2, final int i3, final IFetchCategoryEffectListener listener, final C0GDR c0gdr, final String panel, final String str, final String str2, Map map, final boolean z) {
        Intrinsics.checkNotNullParameter(c0gdr, "<this>");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        c0gdr.LJJLIIIJILLIZJL(i, i2, i3, new IFetchCategoryEffectListener() { // from class: X.0G4l
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(CategoryPageModel categoryPageModel) {
                listener.onSuccess(categoryPageModel);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
            public final void onFail(ExceptionResult exceptionResult) {
                c0gdr.LJJIJL(i, i2, i3, listener, panel, str, str2, !z);
            }
        }, panel, str, str2, map, z);
    }

    public static final void LIZLLL(final int i, final int i2, final int i3, final IFetchCategoryEffectListener listener, final C0GDR c0gdr, final String panel, final String category, final String str, final Map map, boolean z) {
        Intrinsics.checkNotNullParameter(c0gdr, "<this>");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (z) {
            c0gdr.LJJLIIIJILLIZJL(i, i2, i3, listener, panel, category, str, map, z);
        } else {
            C0GDR.Z2.getClass();
            c0gdr.LJJJZ(panel, category, 1, null, new ICheckChannelListener() { // from class: X.0G4g
                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelFailed(ExceptionResult exceptionResult) {
                    C0GDR c0gdr2 = c0gdr;
                    String str2 = panel;
                    String str3 = category;
                    c0gdr2.LJJLIIIJILLIZJL(i, i2, i3, listener, str2, str3, str, map, true);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelSuccess(boolean z2) {
                    C0GDR c0gdr2 = c0gdr;
                    String str2 = panel;
                    String str3 = category;
                    C413780G4f.LIZ(i, i2, i3, listener, c0gdr2, str2, str3, str, map, !z2);
                }
            });
        }
    }

    public static final void LJI(final C0GDR c0gdr, final String panel, final boolean z, final String str, final int i, final int i2, final int i3, final String str2, final boolean z2, boolean z3, boolean z4, final IFetchPanelInfoListener listener) {
        Intrinsics.checkNotNullParameter(c0gdr, "<this>");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if ((Intrinsics.areEqual(panel, "default") || Intrinsics.areEqual(panel, "livestreaming")) && z3) {
            if (z2) {
                c0gdr.LJIILIIL(panel, z, str, i, i2, i3, str2, false, z4, new IFetchPanelInfoListener() { // from class: X.0G4e
                    public final /* synthetic */ boolean LJIIIZ = false;

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(PanelInfoModel response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                        listener.onSuccess(response);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        c0gdr.LJIILIIL(panel, z, str, i, i2, i3, str2, !this.LJIIIZ, false, listener);
                    }
                });
                return;
            } else {
                c0gdr.LJIIJ(i, i2, new IFetchPanelInfoListener() { // from class: X.0G4i
                    public final /* synthetic */ boolean LJII = false;

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(PanelInfoModel response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                        listener.onSuccess(response);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        C0GDR c0gdr2 = c0gdr;
                        String str3 = panel;
                        boolean z5 = z;
                        c0gdr2.LJIIJ(i, i2, listener, str3, str, z5, !this.LJII);
                    }
                }, panel, str, z, false);
                return;
            }
        }
        C0GDR.Z2.getClass();
        c0gdr.LJJJZ(panel, str, 2, null, new ICheckChannelListener() { // from class: X.0G4j
            @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
            public final void checkChannelFailed(ExceptionResult exceptionResult) {
                C0GDR c0gdr2 = c0gdr;
                String str3 = panel;
                boolean z5 = z;
                String str4 = str;
                c0gdr2.LJJJI(i, i2, listener, str3, str4, z5, true, z2);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
            public final void checkChannelSuccess(boolean z5) {
                final boolean z6 = !z5;
                final C0GDR c0gdr2 = c0gdr;
                final String panel2 = panel;
                final boolean z7 = z;
                final String str3 = str;
                final int i4 = i;
                final int i5 = i2;
                final IFetchPanelInfoListener listener2 = listener;
                final boolean z8 = z2;
                Intrinsics.checkNotNullParameter(c0gdr2, "<this>");
                Intrinsics.checkNotNullParameter(panel2, "panel");
                Intrinsics.checkNotNullParameter(listener2, "listener");
                c0gdr2.LJJJI(i4, i5, new IFetchPanelInfoListener() { // from class: X.0G4k
                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(PanelInfoModel response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                        listener2.onSuccess(response);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        boolean z9 = !z6;
                        C0GDR c0gdr3 = c0gdr2;
                        String str4 = panel2;
                        boolean z10 = z7;
                        c0gdr3.LJJJI(i4, i5, listener2, str4, str3, z10, z9, z8);
                    }
                }, panel2, str3, z7, z6, z8);
            }
        });
    }
}
