package X;

import X.C2268221DjV;
import Y.ACallableS405S0100000_18;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseException;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishConfigModel;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.wavepublish.CompileTask$updateDraft$1;
import com.ss.android.vesdk.VEWatermarkParam;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0TYR, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TYR extends AbstractC753930Tb2 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2286m = 0;
    public SynthetiseResult a;
    public C21448618q1 b;
    public C0S1E c;
    public VideoPublishEditModel d;
    public C745140T4r e;
    public C0T41 f;
    public C0T50 g;
    public VEWatermarkParam h;
    public PublishConfigModel i;
    public final C754240TbX j = new C754240TbX(1000, true);
    public volatile boolean k;
    public volatile boolean l;

    /* JADX WARN: Removed duplicated region for block: B:150:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0438 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x07ff  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x073c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:407:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // X.AbstractC753930Tb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0T42 r29, X.C0R93 r30) {
        /*
            Method dump skipped, instructions count: 2115
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TYR.LIZJ(X.0T42, X.0R93):void");
    }

    public final void LJFF() {
        Task.callInBackground(new ACallableS405S0100000_18(this, 17));
        SynthetiseResult synthetiseResult = this.a;
        if (synthetiseResult != null && synthetiseResult.outputFile != null) {
            SynthetiseResult synthetiseResult2 = this.a;
            if (synthetiseResult2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("result");
                synthetiseResult2 = null;
            }
            File file = new File(synthetiseResult2.outputFile);
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("incompleteFile delete incompleteFile : ");
                sb.append(file);
                C745930T7s.LIZ(StringBuilderCache.release(sb));
            }
            VEWatermarkParam vEWatermarkParam = this.h;
            if (vEWatermarkParam != null) {
                Intrinsics.checkNotNull(vEWatermarkParam);
                if (!TextUtils.isEmpty(vEWatermarkParam.extFile)) {
                    VEWatermarkParam vEWatermarkParam2 = this.h;
                    Intrinsics.checkNotNull(vEWatermarkParam2);
                    File file2 = new File(vEWatermarkParam2.extFile);
                    if (file2.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("incompleteWatermarkFile delete incompleteWatermarkFile : ");
                        sb2.append(file2);
                        C745930T7s.LIZ(StringBuilderCache.release(sb2));
                    }
                }
            }
        }
    }

    @Override // X.AbstractC753930Tb2
    public final boolean LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C21448618q1 c21448618q1 = this.b;
        if (c21448618q1 != null) {
            c21448618q1.cancelUpload();
        }
        LJFF();
        callback.LIZ(null);
        return true;
    }

    public final boolean LIZLLL(long j, long j2) {
        boolean z;
        if (j < j2) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkDiskAlmostFull videoSize:");
        long j3 = 1024;
        sb.append((j / j3) / j3);
        sb.append("M sdAvailableSize:");
        sb.append((j2 / j3) / j3);
        sb.append("M isEnough:");
        sb.append(z);
        C745930T7s.LIZ(StringBuilderCache.release(sb));
        return z;
    }

    public static void LJI(VideoPublishEditModel videoPublishEditModel, final String str, final boolean z) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final String draftPrimaryKey = videoPublishEditModel.getDraftPrimaryKey();
        if (draftPrimaryKey == null && (draftPrimaryKey = videoPublishEditModel.getEditContextModel().getCreationId()) == null) {
            draftPrimaryKey = "";
        }
        if (!C416000GCt.LIZ()) {
            C1301720jrz.LIZLLL(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.wavepublish.CompileTask$updateDraft$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r0v9, types: [T, com.ss.android.ugc.aweme.draft.model.AwemeDraft] */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    if (!TextUtils.isEmpty(draftPrimaryKey)) {
                        IAVDraftService iAVDraftServiceDraftService = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).draftService();
                        objectRef.element = iAVDraftServiceDraftService.queryDraft(1, draftPrimaryKey);
                        AwemeDraft awemeDraft = objectRef.element;
                        if (awemeDraft != null) {
                            boolean z2 = z;
                            String str2 = str;
                            awemeDraft.LJLJLJ().setPublishPhaseIsAfterSynthesis(z2);
                            awemeDraft.LJLJLJ().setSynthesisProductHash(str2);
                            C2268221DjV.LIZ().LJJIIZ();
                            DraftServiceOld.LIZ.LJ(DraftSaveFrom.UPDATE_SYS.getUniqueCode(), null, awemeDraft);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new CompileTask$updateDraft$1(draftPrimaryKey, z, str, null), 2, null);
        }
    }

    public final void LJ(C0R93 c0r93, SynthetiseException synthetiseException, int i, boolean z) {
        AsyncCompileController asyncCompileController = AsyncCompileController.LIZ;
        C0T41 c0t41 = this.f;
        if (c0t41 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editModelContainer");
            c0t41 = null;
        }
        String creationId = c0t41.LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        asyncCompileController.LJIIJ(i, creationId, synthetiseException);
        if (!z) {
            c0r93.LIZJ(i, synthetiseException);
            C21448618q1 c21448618q1 = this.b;
            if (c21448618q1 != null) {
                c21448618q1.LJ(false);
            }
        }
        LJFF();
    }
}
