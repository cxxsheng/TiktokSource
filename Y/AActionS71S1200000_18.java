package Y;

import X.C0TUA;
import X.C0TV2;
import X.C2317371Fga;
import X.C540660L2f;
import android.graphics.Bitmap;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniOriginSoundUploader;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.aweme.tools.extract.NewCoverEditExtractor;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.functions.Action;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class AActionS71S1200000_18 implements Action {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$0(AActionS71S1200000_18 aActionS71S1200000_18) {
        ((InfiniOriginSoundUploader) aActionS71S1200000_18.l1).getClass();
        InfiniOriginSoundUploader.LIZ("post result", false);
        if (((ArrayList) ((Ref.ObjectRef) aActionS71S1200000_18.l2).element).isEmpty()) {
            ((InfiniOriginSoundUploader) aActionS71S1200000_18.l1).getClass();
            InfiniOriginSoundUploader.LIZ("return post cause empty", false);
            return;
        }
        InfiniOriginSoundUploader infiniOriginSoundUploader = (InfiniOriginSoundUploader) aActionS71S1200000_18.l1;
        String awemeId = aActionS71S1200000_18.s0;
        Iterable<C0TV2> iterable = (Iterable) ((Ref.ObjectRef) aActionS71S1200000_18.l2).element;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (C0TV2 c0tv2 : iterable) {
            final String str = c0tv2.LIZ;
            final String str2 = c0tv2.LIZJ;
            arrayList.add(new Object(str, str2) { // from class: X.0TV1

                @SerializedName("tos_uri")
                public final String LIZ;

                @SerializedName("audio_uri")
                public String LIZIZ;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0TV1)) {
                        return false;
                    }
                    C0TV1 c0tv1 = (C0TV1) obj;
                    return Intrinsics.areEqual(this.LIZ, c0tv1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0tv1.LIZIZ);
                }

                public final int hashCode() {
                    int iHashCode = this.LIZ.hashCode() * 31;
                    String str3 = this.LIZIZ;
                    return iHashCode + (str3 == null ? 0 : str3.hashCode());
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("UploadAudioRequest(tosId=");
                    sb.append(this.LIZ);
                    sb.append(", audioVid=");
                    sb.append(this.LIZIZ);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                {
                    Intrinsics.checkNotNullParameter(str, "tosId");
                    this.LIZ = str;
                    this.LIZIZ = str2;
                }
            });
        }
        infiniOriginSoundUploader.getClass();
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNull(strLIZIZ);
        InfiniOriginSoundUploader.InfiniAudioUploadApi infiniAudioUploadApi = (InfiniOriginSoundUploader.InfiniAudioUploadApi) CreativeNetworkFactory.LIZ(strLIZIZ, InfiniOriginSoundUploader.InfiniAudioUploadApi.class, 1305, null);
        String json = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, arrayList);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Task<BaseResponse> taskUploadAudio = infiniAudioUploadApi.uploadAudio(awemeId, json);
        final InfiniOriginSoundUploader infiniOriginSoundUploader2 = (InfiniOriginSoundUploader) aActionS71S1200000_18.l1;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aActionS71S1200000_18.l2;
        final String str3 = aActionS71S1200000_18.s0;
        taskUploadAudio.continueWith(new Continuation() { // from class: X.0TV8
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (task.isFaulted()) {
                    infiniOriginSoundUploader2.getClass();
                    InfiniOriginSoundUploader.LIZ("post result fail", true);
                    Ref.ObjectRef<ArrayList<C0TV2>> objectRef2 = objectRef;
                    String str4 = str3;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("success", "0");
                        ArrayList<C0TV2> arrayList2 = objectRef2.element;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator<T> it = arrayList2.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(((C0TV2) it.next()).LIZJ);
                        }
                        jSONObject.put("success_mid", arrayList3.toString());
                        jSONObject.put("aweme_id", str4);
                        Exception error = task.getError();
                        Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
                        jSONObject.put("errorDesc", C0TV9.LIZ(error));
                        TerminalMonitor.monitorDuration("aweme_movie_publish_log", new JSONObject().put("duration", 0), jSONObject);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.InfiniOriginSoundUploader$uploadSlidesAudio$disposable$6$task$2", "the2", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                } else {
                    infiniOriginSoundUploader2.getClass();
                    InfiniOriginSoundUploader.LIZ("post result success", false);
                    Ref.ObjectRef<ArrayList<C0TV2>> objectRef3 = objectRef;
                    String str5 = str3;
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("success", ProfileManager.VERSION);
                        ArrayList<C0TV2> arrayList4 = objectRef3.element;
                        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                        Iterator<T> it2 = arrayList4.iterator();
                        while (it2.hasNext()) {
                            arrayList5.add(((C0TV2) it2.next()).LIZJ);
                        }
                        jSONObject2.put("success_mid", arrayList5.toString());
                        jSONObject2.put("aweme_id", str5);
                        TerminalMonitor.monitorDuration("aweme_movie_publish_log", new JSONObject().put("duration", 0), jSONObject2);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.inf.InfiniOriginSoundUploader$uploadSlidesAudio$disposable$6$task$2", "the2", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                return Unit.INSTANCE;
            }
        }).waitForCompletion();
    }

    public static final void run$1(AActionS71S1200000_18 aActionS71S1200000_18) {
        ExtractFramesModel extractFramesModel;
        NewCoverEditExtractor newCoverEditExtractor = (NewCoverEditExtractor) aActionS71S1200000_18.l1;
        String str = aActionS71S1200000_18.s0;
        newCoverEditExtractor.getClass();
        Bitmap bitmapLIZIZ = C540660L2f.LIZIZ(str, ExtractFrameConfig.LIZ, Bitmap.Config.ARGB_4444);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(newCoverEditExtractor.LJII);
        sb.append("extract-frame-new_cover_edit-");
        sb.append(System.currentTimeMillis());
        sb.append(".jpg");
        String strRelease = StringBuilderCache.release(sb);
        C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZIZ, new File(strRelease));
        if (FileUtils.LIZJ(strRelease) && (extractFramesModel = ((NewCoverEditExtractor) aActionS71S1200000_18.l1).LJI) != null) {
            String extractFramesDir = extractFramesModel.getExtractFramesDir();
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            if (!StringsKt__StringsJVMKt.endsWith$default(extractFramesDir, separator, false, 2, null)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(extractFramesDir);
                sb2.append(separator);
                extractFramesDir = StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(extractFramesDir);
            sb3.append("new_cover_edit.jpg");
            String strRelease2 = StringBuilderCache.release(sb3);
            FileUtils.LJFF(strRelease, strRelease2);
            ((NewCoverEditExtractor) aActionS71S1200000_18.l1).LJI.addFrameAtLastSegment(new FrameItem(strRelease2, 1, -1, false, null, null));
            FileUtils.LJIJ(((NewCoverEditExtractor) aActionS71S1200000_18.l1).LJII);
        }
        ((C0TUA) aActionS71S1200000_18.l2).LIZ(true);
        ((NewCoverEditExtractor) aActionS71S1200000_18.l1).LJII();
        ((NewCoverEditExtractor) aActionS71S1200000_18.l1).LJFF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AActionS71S1200000_18(Object obj, InfiniOriginSoundUploader infiniOriginSoundUploader, Ref.ObjectRef<ArrayList<C0TV2>> objectRef, String str) {
        this.$t = str;
        this.l1 = obj;
        this.l2 = infiniOriginSoundUploader;
        this.s0 = objectRef;
    }
}
