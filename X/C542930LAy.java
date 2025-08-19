package X;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.impls.MomentPublishServiceImpl$publishWithEditComposer$3;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerCompat;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS17S1201000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0LAy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542930LAy implements C0LB7 {
    public static InterfaceC542940LAz LIZIZ;
    public static final ConcurrentHashMap<String, PublishCallback> LIZJ = new ConcurrentHashMap<>();
    public final CoroutineScope LIZ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));

    @Override // X.C0LB7
    public final boolean LIZIZ(Activity activity) {
        boolean z = false;
        if (activity != null && !activity.isFinishing()) {
            z = true;
        }
        return !z;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat] */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat] */
    @Override // X.C0LB7
    public final long LIZ(Activity activity, IMomentPublishModel momentPublishModel, InterfaceC542940LAz callback) {
        String strSubstring;
        int iIntValue;
        String string;
        Intrinsics.checkNotNullParameter(momentPublishModel, "momentPublishModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        PublishModel publishModel = null;
        if (activity == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("silentPublish activity is null, skip publishId=");
            sb.append(momentPublishModel.getPublishId());
            C1771850w6G.LIZJ("MomentPublishService", StringBuilderCache.release(sb));
            callback.LIZ(new C0LB2(null));
            return -1L;
        }
        String filePath = momentPublishModel.getFilePath();
        String str = "";
        if (filePath == null) {
            filePath = "";
        }
        int videoDuration = momentPublishModel.getVideoDuration() / 1000;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (momentPublishModel.getVideoType() == 25) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("EditComposer real start silentPublish photo ");
            sb2.append(filePath);
            C1771850w6G.LJI("MomentPublishService", StringBuilderCache.release(sb2));
            objectRef.element = CreationDslKt.editor(new ALambdaS94S1200000_12(this, momentPublishModel, filePath, 3));
        } else if (momentPublishModel.getVideoType() == 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) filePath, separator, 0, false, 6, (Object) null);
            if (iLastIndexOf$default == -1) {
                strSubstring = "";
            } else {
                strSubstring = filePath.substring(0, iLastIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            sb3.append(strSubstring);
            sb3.append(System.nanoTime());
            sb3.append("_tmp.mp4");
            String strRelease = StringBuilderCache.release(sb3);
            FileUtils.LJFF(filePath, strRelease);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("EditComposer real start silentPublish video ");
            sb4.append(strRelease);
            C1771850w6G.LJI("MomentPublishService", StringBuilderCache.release(sb4));
            objectRef.element = CreationDslKt.editor(new ALambdaS17S1201000_12(this, momentPublishModel, videoDuration, strRelease, 0));
        }
        PublishComposerCompat publishComposerCompatPublish = CreationDslKt.publish(new ALambdaS485S0200000_12(this, momentPublishModel, 53));
        BizDataCompat bizDataCompatBizData = CreationDslKt.bizData(new ALambdaS508S0200000_35(momentPublishModel, this, 25));
        if (objectRef.element != 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            IExternalService iExternalServiceEnsureReady = IExternalService.Companion.ensureReady();
            Bundle extras = activity.getIntent().getExtras();
            if (extras != null && (string = extras.getString("extra_plus_icon_type")) != null) {
                str = string;
            }
            int i = !Intrinsics.areEqual(momentPublishModel.getContentSource(), "upload") ? 1 : 0;
            if (momentPublishModel.getCoverFilePath() != null && Intrinsics.areEqual(momentPublishModel.getSourceType(), "voice")) {
                CoverPublishModel coverPublishModel = new CoverPublishModel(new EffectTextModel(false, null, null, null, null), -1.0f, 0.0f, 0.0f, momentPublishModel.getCoverFilePath(), false, 0.0f, -1, false, null, null, 0, -1.0f, -1.0f, false);
                String coverFilePath = momentPublishModel.getCoverFilePath();
                String coverFilePath2 = momentPublishModel.getCoverFilePath();
                Integer canvasHeight = momentPublishModel.getCanvasHeight();
                int iIntValue2 = 1080;
                if (canvasHeight != null) {
                    iIntValue = canvasHeight.intValue();
                } else {
                    iIntValue = 1080;
                }
                Integer canvasWidth = momentPublishModel.getCanvasWidth();
                if (canvasWidth != null) {
                    iIntValue2 = canvasWidth.intValue();
                }
                publishModel = new PublishModel(null, 0.0f, null, null, null, false, null, 0.0f, 0.0f, null, new ArrayList(), null, coverPublishModel, false, false, 0, 0, null, null, new ArrayList(), new ArrayList(), false, null, null, null, null, new ArrayList(), null, false, false, new NleCoverEditDraftModel(coverFilePath2, null, null, null, coverFilePath, null, new CoverClipParams(0L, false, null, 0, 0, 0, momentPublishModel.getCoverFilePath(), iIntValue2, iIntValue, new ArrayList(), new ArrayList()), new ArrayList(), new ArrayList(), false, null, null), false, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), false, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            }
            LIZIZ = callback;
            BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new MomentPublishServiceImpl$publishWithEditComposer$3(iExternalServiceEnsureReady, activity, objectRef, publishComposerCompatPublish, bizDataCompatBizData, i, str, publishModel, null), 3, null);
            return jElapsedRealtime;
        }
        return 0L;
    }
}
