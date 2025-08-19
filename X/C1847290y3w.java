package X;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.familiar.feed.api.PropReplaceService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847290y3w extends AbstractC1847310y3y implements StatefulMethod {
    public C702260RZt d;
    public C0RHL e;
    public AppCompatActivity f;

    public final void LIZJ(String str, CompletionBlock completionBlock) {
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, str, null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.effectmanager.common.task.ExceptionResult r5, com.bytedance.ies.xbridge.model.idl.CompletionBlock<X.InterfaceC1847330y40> r6) {
        /*
            r4 = this;
            if (r5 == 0) goto L8
            java.lang.String r0 = r5.getMsg()
            if (r0 != 0) goto La
        L8:
            java.lang.String r0 = ""
        La:
            r4.LIZJ(r0, r6)
            r3 = 0
            if (r5 == 0) goto L54
            int r0 = r5.getErrorCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L54
            int r1 = r2.intValue()
            r0 = 2003(0x7d3, float:2.807E-42)
            if (r1 != r0) goto L34
            r1 = 2131829874(0x7f112472, float:1.929273E38)
        L25:
            androidx.appcompat.app.AppCompatActivity r0 = r4.f
            if (r0 != 0) goto L32
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L2e:
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZIZ(r1, r3)
            return
        L32:
            r3 = r0
            goto L2e
        L34:
            int r1 = r2.intValue()
            r0 = 2006(0x7d6, float:2.811E-42)
            if (r1 != r0) goto L40
            r1 = 2131866922(0x7f11b52a, float:1.9367872E38)
            goto L25
        L40:
            int r1 = r2.intValue()
            r0 = 2004(0x7d4, float:2.808E-42)
            if (r1 == r0) goto L50
            int r1 = r2.intValue()
            r0 = 2002(0x7d2, float:2.805E-42)
            if (r1 != r0) goto L54
        L50:
            r1 = 2131831434(0x7f112a8a, float:1.9295893E38)
            goto L25
        L54:
            r1 = 2131831951(0x7f112c8f, float:1.9296942E38)
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1847290y3w.LIZLLL(com.ss.android.ugc.effectmanager.common.task.ExceptionResult, com.bytedance.ies.xbridge.model.idl.CompletionBlock):void");
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        final InterfaceC1847320y3z params = (InterfaceC1847320y3z) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
        if (contextProviderFactory == null) {
            LIZJ("ContextProviderFactory not found", callback);
            return;
        }
        C0RHL c0rhl = (C0RHL) contextProviderFactory.provideInstance(C0RHL.class);
        if (c0rhl == null) {
            LIZJ("StickerCoreApiComponent not found", callback);
            return;
        }
        this.e = c0rhl;
        AppCompatActivity appCompatActivity = (AppCompatActivity) contextProviderFactory.provideInstance(AppCompatActivity.class);
        if (appCompatActivity == null) {
            LIZJ("activity not found", callback);
            return;
        }
        this.f = appCompatActivity;
        InterfaceC1388640m8B interfaceC1388640m8B = (InterfaceC1388640m8B) contextProviderFactory.provideInstance(InterfaceC1388640m8B.class);
        if (interfaceC1388640m8B == null) {
            LIZJ("StudioContainerClose not found", callback);
            return;
        }
        final InterfaceC687550QrG interfaceC687550QrG = (InterfaceC687550QrG) contextProviderFactory.provideInstance(InterfaceC687550QrG.class);
        if (interfaceC687550QrG == null) {
            LIZJ("CameraApiComponent not found", callback);
            return;
        }
        C0RHL c0rhl2 = this.e;
        AppCompatActivity appCompatActivity2 = null;
        if (c0rhl2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerApi");
            c0rhl2 = null;
        }
        Effect effectLIZLLL = C700060RRh.LIZLLL(c0rhl2);
        if (effectLIZLLL != null) {
            if (!Intrinsics.areEqual(effectLIZLLL.getEffectId(), params.getProp_id()) && !Intrinsics.areEqual(effectLIZLLL.getParentId(), params.getProp_id())) {
                if (params.getProp_id().length() > 0) {
                    C0RHL c0rhl3 = this.e;
                    if (c0rhl3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stickerApi");
                        c0rhl3 = null;
                    }
                    C700060RRh.LJIIIIZZ(c0rhl3, null);
                }
            } else {
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1847330y40.class), null, 2, null);
                interfaceC1388640m8B.LIZ();
                return;
            }
        }
        interfaceC1388640m8B.LIZ();
        C692300Qyv c692300QyvOS0 = interfaceC687550QrG.oS0();
        AppCompatActivity appCompatActivity3 = this.f;
        if (appCompatActivity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
        } else {
            appCompatActivity2 = appCompatActivity3;
        }
        c692300QyvOS0.observe(appCompatActivity2, new C08VT<Boolean>() { // from class: X.0y3x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                    interfaceC687550QrG.oS0().LIZ(this);
                    C0RHL c0rhl4 = this.e;
                    if (c0rhl4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stickerApi");
                        c0rhl4 = null;
                    }
                    HandlerC285110Azi handlerC285110AziC = c0rhl4.C();
                    final InterfaceC1847320y3z interfaceC1847320y3z = params;
                    final C1847290y3w c1847290y3w = this;
                    final CompletionBlock<InterfaceC1847330y40> completionBlock = callback;
                    handlerC285110AziC.postDelayed(new Runnable() { // from class: X.0y3v
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (interfaceC1847320y3z.getProp_id().length() > 0) {
                                final C1847290y3w c1847290y3w2 = c1847290y3w;
                                String prop_id = interfaceC1847320y3z.getProp_id();
                                final CompletionBlock<InterfaceC1847330y40> completionBlock2 = completionBlock;
                                C0RHL c0rhl5 = c1847290y3w2.e;
                                if (c0rhl5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("stickerApi");
                                    c0rhl5 = null;
                                }
                                C700060RRh.LIZJ(c0rhl5, CollectionsKt__CollectionsJVMKt.listOf(prop_id), null, new IFetchEffectListByIdsListener() { // from class: X.0y3u
                                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                                    public final void onFail(ExceptionResult exceptionResult) {
                                        c1847290y3w2.LIZLLL(exceptionResult, completionBlock2);
                                    }

                                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                    public final void onSuccess(EffectListResponse effectListResponse) {
                                        List<Effect> listEmptyList;
                                        EffectListResponse effectListResponse2 = effectListResponse;
                                        if (effectListResponse2 == null || (listEmptyList = effectListResponse2.getData()) == null) {
                                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                        }
                                        if (!listEmptyList.isEmpty()) {
                                            if (effectListResponse2 != null) {
                                                List<Effect> collection = effectListResponse2.getCollection();
                                                if (collection != null && (!collection.isEmpty())) {
                                                    C0RHL c0rhl6 = c1847290y3w2.e;
                                                    if (c0rhl6 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("stickerApi");
                                                        c0rhl6 = null;
                                                    }
                                                    c0rhl6.B().LJJIJIIJIL().LJIIIZ().LJIIIIZZ(collection);
                                                }
                                                List<Effect> bindEffects = effectListResponse2.getBindEffects();
                                                if (bindEffects != null && (!bindEffects.isEmpty())) {
                                                    C0RHL c0rhl7 = c1847290y3w2.e;
                                                    if (c0rhl7 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("stickerApi");
                                                        c0rhl7 = null;
                                                    }
                                                    c0rhl7.B().LJJIJIIJIL().LJIIIZ().LJIIZILJ(bindEffects);
                                                }
                                            }
                                            final C1847290y3w c1847290y3w3 = c1847290y3w2;
                                            Effect effect = listEmptyList.get(0);
                                            final CompletionBlock<InterfaceC1847330y40> completionBlock3 = completionBlock2;
                                            C0RHL c0rhl8 = c1847290y3w3.e;
                                            if (c0rhl8 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("stickerApi");
                                                c0rhl8 = null;
                                            }
                                            if (c0rhl8.B().LJJIJIIJIL().LJIIJ().LIZ(effect)) {
                                                C0RHL c0rhl9 = c1847290y3w3.e;
                                                if (c0rhl9 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("stickerApi");
                                                    c0rhl9 = null;
                                                }
                                                C700060RRh.LJFF(c0rhl9, CollectionsKt__CollectionsJVMKt.listOf(effect), true, true, null, 0, null, null, false, null, null, 16376);
                                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock3, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1847330y40.class), null, 2, null);
                                                return;
                                            }
                                            C702260RZt c702260RZt = new C702260RZt();
                                            PropReplaceService.INSTANCE.isExperimentEnable();
                                            AppCompatActivity appCompatActivity4 = c1847290y3w3.f;
                                            if (appCompatActivity4 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("activity");
                                                appCompatActivity4 = null;
                                            }
                                            c702260RZt.LIZIZ(appCompatActivity4, AFLambdaS334S0000000_36.get$arr$(262));
                                            c702260RZt.LIZJ(0);
                                            c1847290y3w3.d = c702260RZt;
                                            C0RHL c0rhl10 = c1847290y3w3.e;
                                            if (c0rhl10 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("stickerApi");
                                                c0rhl10 = null;
                                            }
                                            C700060RRh.LJFF(c0rhl10, CollectionsKt__CollectionsJVMKt.listOf(effect), true, true, new C0RVP() { // from class: X.0y3t
                                                @Override // X.C0RVP
                                                public final void onDownloading(Effect effect2, Bundle bundle) {
                                                }

                                                @Override // X.C0RVP
                                                public final void onSuccess(Effect effect2, Bundle bundle) {
                                                    C1847290y3w c1847290y3w4 = c1847290y3w3;
                                                    C702260RZt c702260RZt2 = c1847290y3w4.d;
                                                    if (c702260RZt2 != null) {
                                                        c702260RZt2.dismissLoading();
                                                    }
                                                    c1847290y3w4.d = null;
                                                    C1847290y3w c1847290y3w5 = c1847290y3w3;
                                                    CompletionBlock<InterfaceC1847330y40> completionBlock4 = completionBlock3;
                                                    c1847290y3w5.getClass();
                                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock4, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1847330y40.class), null, 2, null);
                                                    if (effect2 != null) {
                                                        C0RHL c0rhl11 = c1847290y3w3.e;
                                                        if (c0rhl11 == null) {
                                                            Intrinsics.throwUninitializedPropertyAccessException("stickerApi");
                                                            c0rhl11 = null;
                                                        }
                                                        InterfaceC708950Rkg interfaceC708950RkgYx = c0rhl11.Yx(effect2);
                                                        if (interfaceC708950RkgYx != null) {
                                                            interfaceC708950RkgYx.LIZ(new C702950Rb0<>(effect2, CommonDataState.DOWNLOAD_SUCCESS, 100, null), true);
                                                        }
                                                    }
                                                }

                                                @Override // X.C0RVP
                                                public final void onProgress(Effect effect2, int i, Bundle bundle) {
                                                    C702260RZt c702260RZt2 = c1847290y3w3.d;
                                                    if (c702260RZt2 != null) {
                                                        c702260RZt2.LIZJ(i);
                                                    }
                                                }

                                                @Override // X.C0RVP
                                                public final void onFailed(Effect effect2, ExceptionResult exceptionResult, Bundle bundle) {
                                                    C1847290y3w c1847290y3w4 = c1847290y3w3;
                                                    C702260RZt c702260RZt2 = c1847290y3w4.d;
                                                    if (c702260RZt2 != null) {
                                                        c702260RZt2.dismissLoading();
                                                    }
                                                    c1847290y3w4.d = null;
                                                    c1847290y3w3.LIZLLL(exceptionResult, completionBlock3);
                                                }
                                            }, 0, null, null, false, null, null, 16360);
                                            return;
                                        }
                                        c1847290y3w2.LIZJ("fetch success, but data size is zero", completionBlock2);
                                    }
                                });
                            }
                        }
                    }, 1000L);
                }
            }
        });
    }
}
