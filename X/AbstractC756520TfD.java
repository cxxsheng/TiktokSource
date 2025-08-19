package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0TfD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC756520TfD implements C0SFV {
    public final VideoPublishEditModel editModel;
    public boolean forceUpdate;
    public boolean needExpandCompiledSize;

    public final int ato16(int i) {
        return ((i + 16) - 1) & (-16);
    }

    public final boolean getForceUpdate() {
        return this.forceUpdate;
    }

    public final boolean getNeedExpandCompiledSize() {
        return this.needExpandCompiledSize;
    }

    public final void setForceUpdate(boolean z) {
        this.forceUpdate = z;
    }

    public final void setNeedExpandCompiledSize(boolean z) {
        this.needExpandCompiledSize = z;
    }

    public AbstractC756520TfD(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.editModel = editModel;
    }

    @Override // X.C0SFV
    public int getSourceVideoHeight(boolean z) {
        if (z) {
            return this.editModel.videoHeight();
        }
        return this.editModel.sourceVideoHeight();
    }

    @Override // X.C0SFV
    public int getSourceVideoWidth(boolean z) {
        if (z) {
            return this.editModel.videoWidth();
        }
        return this.editModel.sourceVideoWidth();
    }

    @Override // X.C0SFV
    public void updateCompiledSize(boolean z, boolean z2) {
        this.needExpandCompiledSize = z;
        this.forceUpdate = z2;
        this.editModel.getCoverPublishModel().setNeedExpandCompiledSize(z);
        this.editModel.mVideoCanvasWidth = getCanvasVideoWidth();
        this.editModel.mVideoCanvasHeight = getCanvasVideoHeight();
        this.editModel.getTranscodingModel().setOutputWidth(getCompileVideoWidth());
        this.editModel.getTranscodingModel().setOutputHeight(getCompileVideoHeight());
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseVideoSizeProvider->updateCompiledSize: ");
        sb.append(this.needExpandCompiledSize);
        sb.append(", ");
        sb.append(z2);
        sb.append(", ");
        sb.append(this.editModel.mVideoCanvasWidth);
        sb.append(", ");
        sb.append(this.editModel.mVideoCanvasHeight);
        sb.append(", ");
        sb.append(this.editModel.getTranscodingModel().getOutputWidth());
        sb.append(", ");
        sb.append(this.editModel.getTranscodingModel().getOutputHeight());
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
    }

    public final void logGetVideoFileInfoError(String path, int[] outInfo, int i) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(outInfo, "outInfo");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
            jSONObject.put("errorCode", i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("width = ");
            sb.append(outInfo[0]);
            sb.append(" height = ");
            sb.append(outInfo[1]);
            jSONObject.put("errorDesc", StringBuilderCache.release(sb));
            TerminalMonitor.monitorDuration("service_process_init_video_to_graph", new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.bas140", "lgvifiier", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
