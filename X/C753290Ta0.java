package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.JXPrePublishNoEncryption;
import com.ss.android.ugc.aweme.property.MLVNormalPublishSkipEnc;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.upload.PublishResultState;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadWaitTimeCounter;
import com.ss.android.ugc.aweme.shortvideo.upload.terminal.WaitClickPublishTimeCounter;
import com.ss.bduploader.BDVideoUploader;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ta0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753290Ta0 extends AbstractC753930Tb2 {
    public C21448618q1 b;

    /* renamed from: m, reason: collision with root package name */
    public C0T50 f2287m;
    public CreationData n;
    public InfiniPackData o;
    public C0T40 p;
    public InterfaceC753430TaE q;
    public final String a = "PUBLISH";
    public final int c = C2268221DjV.LIZ().LJIJJLI().getPreUploadEncryptionMode(0);
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(825));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(826));
    public final long f = -1;
    public final long g = -1;
    public long h = -1;
    public long i = -1;
    public long j = -1;
    public long k = -1;
    public long l = -1;

    public final UploadWaitTimeCounter LJ() {
        return (UploadWaitTimeCounter) this.d.getValue();
    }

    public final C0T4S LJFF() {
        long jElapsed;
        long length;
        long j;
        long jMax;
        C0T50 c0t50 = this.f2287m;
        if (c0t50 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
            c0t50 = null;
        }
        if (c0t50.LIZ.isSkipEnc()) {
            jElapsed = 0;
        } else {
            jElapsed = ((WaitClickPublishTimeCounter) this.e.getValue()).LIZ().elapsed(TimeUnit.MILLISECONDS);
        }
        long jElapsed2 = LJ().LIZ().elapsed(TimeUnit.MILLISECONDS);
        long j2 = this.f;
        long j3 = this.g;
        C21448618q1 c21448618q1 = this.b;
        if (c21448618q1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadStrategy");
            c21448618q1 = null;
        }
        if (c21448618q1.LJII) {
            length = c21448618q1.LJIILIIL.length();
        } else {
            length = -1;
        }
        long j4 = this.i;
        long j5 = this.h;
        long j6 = j4 - j5;
        long j7 = this.j;
        if (j7 > 0) {
            j = j7 - j5;
        } else {
            j = 0;
        }
        C0T50 c0t502 = this.f2287m;
        if (c0t502 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
            c0t502 = null;
        }
        if (c0t502.LIZ.isSkipEnc()) {
            jMax = this.j;
        } else {
            jMax = Math.max(this.j, this.l);
        }
        long j8 = this.k;
        long j9 = 0;
        if (j8 > 0) {
            j9 = j8 - jMax;
        }
        return new C0T4S(jElapsed, jElapsed2, j2, j3, length, 0, j6, j, j9, 128);
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZIZ(Object info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (info instanceof C351701Ia) {
            info.getClass();
            this.i = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    @Override // X.AbstractC753930Tb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(X.AbstractC745160T4t r6, com.bytedance.wave.core.WaveNode.CancelCallback r7) {
        /*
            r5 = this;
            java.lang.String r0 = "cause"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6 instanceof X.C745170T4u
            r3 = 1
            java.lang.String r4 = "uploadStrategy"
            r2 = 0
            if (r0 == 0) goto L22
            X.18q1 r0 = r5.b
            if (r0 != 0) goto L20
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
        L19:
            r0 = 0
            r2.LJ(r0)
        L1d:
            r5.q = r7
            return r3
        L20:
            r2 = r0
            goto L19
        L22:
            boolean r0 = com.ss.android.ugc.aweme.property.EnablePublishCompileResultReuse.LIZ()
            if (r0 == 0) goto L5e
            boolean r0 = r6 instanceof X.C745180T4v
            if (r0 == 0) goto L51
            X.0T4v r6 = (X.C745180T4v) r6
            java.lang.Object r1 = r6.LIZ
            boolean r0 = r1 instanceof X.C745200T4x
            if (r0 == 0) goto L4f
            X.0T4x r1 = (X.C745200T4x) r1
            if (r1 == 0) goto L4f
            java.lang.String r1 = r1.LIZIZ
        L3a:
            java.lang.String r0 = "exit_publish_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L51
            X.18q1 r0 = r5.b
            if (r0 != 0) goto L4d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
        L49:
            r2.LJIILJJIL(r3)
            goto L1d
        L4d:
            r2 = r0
            goto L49
        L4f:
            r1 = r2
            goto L3a
        L51:
            X.18q1 r0 = r5.b
            if (r0 != 0) goto L5c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
        L58:
            r2.cancelUpload()
            goto L1d
        L5c:
            r2 = r0
            goto L58
        L5e:
            X.18q1 r0 = r5.b
            if (r0 != 0) goto L69
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
        L65:
            r2.cancelUpload()
            goto L1d
        L69:
            r2 = r0
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C753290Ta0.LIZ(X.0T4t, com.bytedance.wave.core.WaveNode$CancelCallback):boolean");
    }

    public final void LJI(BDVideoUploader bDVideoUploader, CreationData creationData) throws JSONException {
        InfiniPackSyntheticData syntheticData;
        JSONObject jSONObject = new JSONObject();
        boolean z = true;
        if (creationData.getEditContextModel().getOrigin() != 1) {
            z = false;
        }
        jSONObject.put("is_from_shoot", z);
        jSONObject.put("is_from_activity", C343401Ev.LIZ(creationData.getEditContextModel().getActivityVideoType()));
        bDVideoUploader.setStringValue(62, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (syntheticData = infiniPackData.getSyntheticData()) != null) {
            int totalPlayDuration = syntheticData.getTotalPlayDuration();
            int iLJJLJ = CreationReviewerExtKt.LJJLJ(creationData);
            ToolsLogBusiness.EditPrePublish editPrePublish = ToolsLogBusiness.EditPrePublish.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[InfiniSingleVideoUploadTask:setUserReference] videoDuration: ");
            sb.append(totalPlayDuration);
            sb.append(", bitrate: ");
            sb.append(iLJJLJ);
            StringBuilderCache.release(sb);
            C1G59.LJ(editPrePublish);
            if (totalPlayDuration > 0) {
                TreeMap<String, Object> treeMap = new TreeMap<>();
                treeMap.put("durationMs", Integer.valueOf(totalPlayDuration));
                treeMap.put("bitrateKb", Integer.valueOf(iLJJLJ));
                bDVideoUploader.setEstimatedVideoInfo(treeMap);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0236  */
    /* JADX WARN: Type inference failed for: r0v81, types: [X.18q1] */
    /* JADX WARN: Type inference failed for: r23v0, types: [X.18q1] */
    @Override // X.AbstractC753930Tb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0T42 r27, X.C0R93 r28) {
        /*
            Method dump skipped, instructions count: 981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C753290Ta0.LIZJ(X.0T42, X.0R93):void");
    }

    public final void LIZLLL(final BDVideoUploader bDVideoUploader, C21448618q1 c21448618q1, C0T5N c0t5n, boolean z) {
        C0T50 c0t50 = null;
        if (JXPrePublishNoEncryption.LIZ()) {
            C0T50 c0t502 = this.f2287m;
            if (c0t502 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
            } else {
                c0t50 = c0t502;
            }
            c0t50.LIZ.setSkipEnc(true);
            bDVideoUploader.setPreUploadEncryptionMode(0);
            bDVideoUploader.allowMergeUpload();
            return;
        }
        if (z || (((Boolean) MLVNormalPublishSkipEnc.LIZ.getValue()).booleanValue() && c0t5n != null && c0t5n.LIZ)) {
            C0T50 c0t503 = this.f2287m;
            if (c0t503 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
            } else {
                c0t50 = c0t503;
            }
            c0t50.LIZ.setSkipEnc(true);
            bDVideoUploader.setPreUploadEncryptionMode(0);
            bDVideoUploader.allowMergeUpload();
            return;
        }
        bDVideoUploader.setPreUploadEncryptionMode(this.c);
        c21448618q1.LJIIIZ = new InterfaceC753590TaU() { // from class: X.0TaR
            @Override // X.InterfaceC753590TaU
            public final void LIZ(PublishResultState resultState) {
                Intrinsics.checkNotNullParameter(resultState, "resultState");
                if (resultState == PublishResultState.CANCEL) {
                    C1G59.LJIILJJIL(C0GHI.LIZIZ, "UploadTask", "uploader.cancelUpload");
                    bDVideoUploader.cancelUpload();
                }
            }
        };
        if (c0t5n == null) {
            return;
        }
        c0t5n.LIZIZ(new ALambdaS543S0200000_18(this, bDVideoUploader, 113));
    }
}
