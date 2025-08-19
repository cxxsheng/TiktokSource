package X;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.FetchState;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0z8Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888590z8Y implements InterfaceC1887230z6M<EncodedImage> {
    public static InterfaceC1888640z8d LIZLLL;
    public final InterfaceC1888230z7y LIZ;
    public final InterfaceC1889000z9D LIZIZ;
    public final NetworkFetcher LIZJ;

    public static void setHeaderInterceptor(InterfaceC1888640z8d interfaceC1888640z8d) {
        LIZLLL = interfaceC1888640z8d;
    }

    public static String bytesToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            int i = b & 255;
            if (i < 16) {
                sb.append(0);
            }
            sb.append(Integer.toHexString(i));
        }
        return sb.toString();
    }

    public final Map<String, String> LIZ(FetchState fetchState, int i) {
        if (!fetchState.getListener().requiresExtraMap(fetchState.getId())) {
            return null;
        }
        return this.LIZJ.getExtraMap(fetchState, i);
    }

    public final void LIZIZ(AbstractC1888620z8b abstractC1888620z8b, FetchState fetchState) throws Throwable {
        long j;
        long jUptimeMillis = SystemClock.uptimeMillis();
        ImageRequest imageRequest = fetchState.getContext().getImageRequest();
        if (fetchState.getContext().isIntermediateResultExpected() && this.LIZJ.shouldPropagate(fetchState)) {
            long lastIntermediateResultTimeMs = jUptimeMillis - fetchState.getLastIntermediateResultTimeMs();
            if (imageRequest.isThumbDataInFetch()) {
                j = 10;
            } else {
                j = 100;
            }
            if (lastIntermediateResultTimeMs >= j) {
                fetchState.setLastIntermediateResultTimeMs(jUptimeMillis);
                fetchState.getListener().onProducerEvent(fetchState.getId(), "NetworkFetchProducer", "intermediate_result");
                LIZJ(abstractC1888620z8b, fetchState.getOnNewResultStatusFlags(), fetchState.getResponseBytesRange(), fetchState.getConsumer(), fetchState.getEncodeImageExtraInfo());
            }
        }
    }

    @Override // X.InterfaceC1887230z6M
    public void produceResults(Consumer<EncodedImage> consumer, ProducerContext producerContext) {
        producerContext.getListener().onProducerStart(producerContext.getId(), "NetworkFetchProducer");
        final FetchState fetchStateCreateFetchState = this.LIZJ.createFetchState(consumer, producerContext);
        InterfaceC1888640z8d interfaceC1888640z8d = LIZLLL;
        if (interfaceC1888640z8d != null) {
            Uri uri = fetchStateCreateFetchState.getUri();
            Object callerContext = fetchStateCreateFetchState.getContext().getCallerContext();
            Map<String, String> httpHeader = fetchStateCreateFetchState.getContext().getImageRequest().getHttpHeader();
            ((C1892090zEC) interfaceC1888640z8d).LIZ(uri, callerContext, httpHeader);
            fetchStateCreateFetchState.getContext().getImageRequest().setHttpHeader(httpHeader);
        }
        this.LIZJ.fetch(fetchStateCreateFetchState, new NetworkFetcher.Callback() { // from class: X.0z8Z
            @Override // com.facebook.imagepipeline.producers.NetworkFetcher.Callback
            public void onCancellation() {
                C1888590z8Y c1888590z8Y = this.LIZIZ;
                FetchState fetchState = fetchStateCreateFetchState;
                fetchState.getListener().onProducerFinishWithCancellation(fetchState.getId(), "NetworkFetchProducer", c1888590z8Y.LIZ(fetchState, -1));
                fetchState.getConsumer().onCancellation();
            }

            @Override // com.facebook.imagepipeline.producers.NetworkFetcher.Callback
            public void onFailure(Throwable th) {
                String strRelease;
                C1888590z8Y c1888590z8Y = this.LIZIZ;
                FetchState fetchState = fetchStateCreateFetchState;
                Map<String, String> mapLIZ = c1888590z8Y.LIZ(fetchState, -1);
                if (mapLIZ == null) {
                    mapLIZ = new HashMap<>(1);
                }
                if (c1888590z8Y.LIZJ == null) {
                    strRelease = "null";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c1888590z8Y.LIZJ.getClass().getName());
                    sb.append(", ");
                    sb.append(c1888590z8Y.LIZJ.toString());
                    strRelease = StringBuilderCache.release(sb);
                }
                mapLIZ.put("NetworkFetcher", strRelease);
                fetchState.getListener().onProducerFinishWithFailure(fetchState.getId(), "NetworkFetchProducer", th, mapLIZ);
                fetchState.getListener().onUltimateProducerReached(fetchState.getId(), "NetworkFetchProducer", false);
                fetchState.getConsumer().onFailure(th);
            }

            /* JADX WARN: Can't wrap try/catch for region: R(28:0|2|(1:4)|5|(1:7)(2:13|(1:15)(1:16))|8|(20:17|(0)(1:20)|21|(1:23)(1:25)|24|78|26|(1:28)|29|(1:31)|32|(1:40)|41|(2:42|(2:(7:83|45|(1:47)|48|(1:50)(1:51)|52|86)(1:85)|84)(1:82))|(3:54|(1:56)|(3:58|(1:60)|61))|62|(1:68)|69|70|(2:72|73)(1:87))(1:12)|80|19|21|(0)(0)|24|78|26|(0)|29|(0)|32|(4:34|36|38|40)|41|(3:42|(0)(0)|84)|(0)|62|(3:64|66|68)|69|70|(0)(0)|(1:(0))) */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0094  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00a1 A[Catch: all -> 0x01c2, TryCatch #0 {all -> 0x01c2, blocks: (B:26:0x009b, B:28:0x00a1, B:29:0x00a6, B:31:0x00ac, B:32:0x00b9, B:34:0x00bf, B:36:0x00c9, B:38:0x00d7, B:40:0x00dd, B:41:0x00f3, B:42:0x00f6, B:45:0x0100, B:47:0x0105, B:48:0x0108, B:50:0x0111, B:52:0x0125, B:51:0x0115, B:54:0x012f, B:56:0x0139, B:58:0x013e, B:60:0x0154, B:61:0x0159, B:62:0x015f, B:64:0x016e, B:66:0x0174, B:68:0x017a, B:69:0x017f), top: B:78:0x009b }] */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00ac A[Catch: all -> 0x01c2, TryCatch #0 {all -> 0x01c2, blocks: (B:26:0x009b, B:28:0x00a1, B:29:0x00a6, B:31:0x00ac, B:32:0x00b9, B:34:0x00bf, B:36:0x00c9, B:38:0x00d7, B:40:0x00dd, B:41:0x00f3, B:42:0x00f6, B:45:0x0100, B:47:0x0105, B:48:0x0108, B:50:0x0111, B:52:0x0125, B:51:0x0115, B:54:0x012f, B:56:0x0139, B:58:0x013e, B:60:0x0154, B:61:0x0159, B:62:0x015f, B:64:0x016e, B:66:0x0174, B:68:0x017a, B:69:0x017f), top: B:78:0x009b }] */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00fe  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x012f A[Catch: all -> 0x01c2, TryCatch #0 {all -> 0x01c2, blocks: (B:26:0x009b, B:28:0x00a1, B:29:0x00a6, B:31:0x00ac, B:32:0x00b9, B:34:0x00bf, B:36:0x00c9, B:38:0x00d7, B:40:0x00dd, B:41:0x00f3, B:42:0x00f6, B:45:0x0100, B:47:0x0105, B:48:0x0108, B:50:0x0111, B:52:0x0125, B:51:0x0115, B:54:0x012f, B:56:0x0139, B:58:0x013e, B:60:0x0154, B:61:0x0159, B:62:0x015f, B:64:0x016e, B:66:0x0174, B:68:0x017a, B:69:0x017f), top: B:78:0x009b }] */
            /* JADX WARN: Removed duplicated region for block: B:72:0x01be  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x012d A[EDGE_INSN: B:82:0x012d->B:53:0x012d BREAK  A[LOOP:0: B:42:0x00f6->B:84:0x00f6], SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
            @Override // com.facebook.imagepipeline.producers.NetworkFetcher.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onResponse(java.io.InputStream r16, int r17) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 460
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1888600z8Z.onResponse(java.io.InputStream, int):void");
            }
        });
    }

    public C1888590z8Y(InterfaceC1888230z7y interfaceC1888230z7y, InterfaceC1889000z9D interfaceC1889000z9D, NetworkFetcher networkFetcher) {
        this.LIZ = interfaceC1888230z7y;
        this.LIZIZ = interfaceC1889000z9D;
        this.LIZJ = networkFetcher;
    }

    public static void LIZJ(AbstractC1888620z8b abstractC1888620z8b, int i, C1791730wcK c1791730wcK, Consumer<EncodedImage> consumer, Map<String, String> map) throws Throwable {
        EncodedImage encodedImage;
        int i2;
        CloseableReference closeableReferenceOf = CloseableReference.of(abstractC1888620z8b.toByteBuffer());
        try {
            encodedImage = new EncodedImage((CloseableReference<PooledByteBuffer>) closeableReferenceOf);
            if (map != null) {
                try {
                    encodedImage.setUri(map.get("url"));
                    int i3 = 0;
                    if (TextUtils.isEmpty(map.get("viewWidth"))) {
                        i2 = 0;
                    } else {
                        i2 = Integer.parseInt(map.get("viewWidth"));
                    }
                    encodedImage.setViewWidth(i2);
                    if (!TextUtils.isEmpty(map.get("viewHeight"))) {
                        i3 = Integer.parseInt(map.get("viewHeight"));
                    }
                    encodedImage.setViewHeight(i3);
                } catch (Throwable th) {
                    th = th;
                    EncodedImage.closeSafely(encodedImage);
                    CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceOf);
                    throw th;
                }
            }
            encodedImage.setExtraInfo(map);
            encodedImage.setBytesRange(c1791730wcK);
            encodedImage.parseMetaData();
            encodedImage.setRequestNetwork();
            consumer.onNewResult(encodedImage, i);
            EncodedImage.closeSafely(encodedImage);
            CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceOf);
        } catch (Throwable th2) {
            th = th2;
            encodedImage = null;
        }
    }
}
