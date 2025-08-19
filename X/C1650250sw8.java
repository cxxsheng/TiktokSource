package X;

import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650250sw8 implements InterfaceC1650300swD, C07VH {
    public final AssetsService a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C1650250sw8(AssetsService assetService) {
        Intrinsics.checkNotNullParameter(assetService, "assetService");
        this.a = assetService;
    }

    @Override // X.InterfaceC1650300swD
    public final Single<C1650540swb> requireAssets(final List<Long> assetIds) {
        Intrinsics.checkNotNullParameter(assetIds, "assetIds");
        final AssetsService assetsService = this.a;
        assetsService.getClass();
        Single<C1650540swb> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0sw9
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<C1650540swb> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final AssetsService assetsService2 = assetsService;
                C1640880sh1.LIZ(assetsService2, assetIds, new InterfaceC1640890sh2() { // from class: X.0swA
                    @Override // X.InterfaceC1640890sh2
                    public final void LIZJ(boolean z) {
                    }

                    @Override // X.InterfaceC1640890sh2
                    public final void LIZIZ(List<C1640270sg2> assetsResult) {
                        Intrinsics.checkNotNullParameter(assetsResult, "assetsResult");
                        C21223317um.LIZ("AssetsService", "cancel download asset");
                        emitter.onError(new Throwable("download asset canceled"));
                    }

                    @Override // X.InterfaceC1640890sh2
                    public final void onFailed(Throwable th) {
                        String message;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("download asset failed: ");
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        sb.append(message);
                        C21223317um.LIZ("AssetsService", StringBuilderCache.release(sb));
                        if (th != null) {
                            emitter.onError(th);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v3, types: [X.0swb, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r2v0, types: [X.0swG, java.lang.Object] */
                    @Override // X.InterfaceC1640890sh2
                    public final void onResult(List<C1640270sg2> assetsResult) {
                        Intrinsics.checkNotNullParameter(assetsResult, "assetsResult");
                        SingleEmitter<C1650540swb> singleEmitter = emitter;
                        assetsService2.getClass();
                        ArrayList arrayList = new ArrayList();
                        for (C1640270sg2 c1640270sg2 : assetsResult) {
                            ?? r2 = new Object() { // from class: X.0swG

                                @SerializedName("resource_id")
                                public long LIZ;

                                @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
                                public String LIZIZ = "";

                                @SerializedName("error_code")
                                public int LIZJ;

                                @SerializedName("assets_type")
                                public int LIZLLL;

                                public final void LIZ(int i) {
                                    this.LIZLLL = i;
                                }

                                public final void LIZIZ(int i) {
                                    this.LIZJ = i;
                                }

                                public final void LIZLLL(long j) {
                                    this.LIZ = j;
                                }

                                public final void LIZJ(String str) {
                                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                                    this.LIZIZ = str;
                                }
                            };
                            r2.LIZLLL(c1640270sg2.LIZ);
                            r2.LIZJ(c1640270sg2.LIZIZ);
                            r2.LIZIZ(c1640270sg2.LIZJ);
                            r2.LIZ(c1640270sg2.LIZLLL);
                            arrayList.add(r2);
                        }
                        ?? r0 = new Object() { // from class: X.0swb

                            @SerializedName("result")
                            public List<C1650330swG> LIZ;

                            public final void LIZ(List<C1650330swG> list) {
                                this.LIZ = list;
                            }
                        };
                        r0.LIZ(arrayList);
                        singleEmitter.onSuccess(r0);
                    }
                }, 3, AssetDownloadPriority.NORMAL);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }
}
