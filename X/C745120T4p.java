package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveException;
import com.google.common.base.Throwables;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.autoretry.AutoRetryMob;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import dmt.av.video.SynthesisSettingsResolverKt;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0T4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745120T4p extends C0T6T {
    public int LJ;
    public boolean LJFF;
    public InterfaceC744940T3x LJI;

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    public C745120T4p() {
        super(null, PublishNodeTag.CREATE_AWEME, 2);
    }

    @Override // X.C0T6T
    public final void LIZLLL(Object sourceTag, C0T42 args) {
        InterfaceC744940T3x interfaceC744940T3x;
        Object next;
        VideoPublishEditModel videoPublishEditModel;
        Object next2;
        CreationData creationData;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            interfaceC744940T3x = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0T41) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0T41)) {
            next = null;
        }
        C0T41 c0t41 = (C0T41) next;
        if (c0t41 != null) {
            videoPublishEditModel = c0t41.LIZ;
        } else {
            videoPublishEditModel = null;
        }
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C744950T3y) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C744950T3y)) {
            next2 = null;
        }
        C744950T3y c744950T3y = (C744950T3y) next2;
        if (c744950T3y != null) {
            creationData = c744950T3y.LIZ;
        } else {
            creationData = null;
        }
        InterfaceC744940T3x interfaceC744940T3xLIZIZ = new C0TEP(videoPublishEditModel, creationData).LIZIZ(0);
        this.LJI = interfaceC744940T3xLIZIZ;
        if (interfaceC744940T3xLIZIZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3xLIZIZ = null;
        }
        this.LJ = SynthesisSettingsResolverKt.LJFF(interfaceC744940T3xLIZIZ);
        InterfaceC744940T3x interfaceC744940T3x2 = this.LJI;
        if (interfaceC744940T3x2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
        } else {
            interfaceC744940T3x = interfaceC744940T3x2;
        }
        this.LJFF = interfaceC744940T3x.isMvThemeVideoType();
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
        String stackTraceAsString = Throwables.getStackTraceAsString(error.getT());
        String strLIZ = C771520U8d.LIZ(error.getT());
        int i3 = 13;
        if (!(error.getT() instanceof ApiServerException) && !NetUtils.LIZJ(C2317371Fga.LIZ)) {
            i3 = 130000;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair(BgAudioManagerClient.API_CALLBACK_EXCEPTION, stackTraceAsString);
        eventJsonBuilderNewBuilder.addValuePair("server_log_id", strLIZ);
        eventJsonBuilderNewBuilder.addValuePair("is_hd_video", Integer.valueOf(this.LJ));
        InterfaceC744940T3x interfaceC744940T3x = this.LJI;
        InterfaceC744940T3x interfaceC744940T3x2 = null;
        if (interfaceC744940T3x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x = null;
        }
        String creationId = interfaceC744940T3x.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
        AutoRetryMob.LIZIZ(creationId, eventJsonBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x3 = this.LJI;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x3 = null;
        }
        C745000T4d.LIZ(interfaceC744940T3x3, eventJsonBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x4 = this.LJI;
        if (interfaceC744940T3x4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
        } else {
            interfaceC744940T3x2 = interfaceC744940T3x4;
        }
        C744990T4c.LIZ(interfaceC744940T3x2, eventJsonBuilderNewBuilder);
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        if (this.LJFF) {
            CreativeMonitorExperiment.LJIIIZ(i3, "aweme_mv_publish_error_rate", jSONObjectBuild);
        }
        CreativeMonitorExperiment.LJIIIZ(i3, "aweme_movie_publish_error_rate_parallel", jSONObjectBuild);
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C704590Rde.LIZIZ());
        String str = "";
        sb.append("");
        eventJsonBuilderNewBuilder.addValuePair("enableHardRecord", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C704590Rde.LIZJ());
        sb2.append("");
        eventJsonBuilderNewBuilder.addValuePair("enableHardSynthetic", StringBuilderCache.release(sb2));
        eventJsonBuilderNewBuilder.addValuePair("is_hd_video", Integer.valueOf(this.LJ));
        InterfaceC744940T3x interfaceC744940T3x = this.LJI;
        InterfaceC744940T3x interfaceC744940T3x2 = null;
        if (interfaceC744940T3x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x = null;
        }
        String creationId = interfaceC744940T3x.getEditContextModel().getCreationId();
        if (creationId != null) {
            str = creationId;
        }
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
        AutoRetryMob.LIZIZ(str, eventJsonBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x3 = this.LJI;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x3 = null;
        }
        C745000T4d.LIZ(interfaceC744940T3x3, eventJsonBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x4 = this.LJI;
        if (interfaceC744940T3x4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
        } else {
            interfaceC744940T3x2 = interfaceC744940T3x4;
        }
        C744990T4c.LIZ(interfaceC744940T3x2, eventJsonBuilderNewBuilder);
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        if (this.LJFF) {
            CreativeMonitorExperiment.LJIIIZ(0, "aweme_mv_publish_error_rate", jSONObjectBuild);
        }
        CreativeMonitorExperiment.LJIIIZ(0, "aweme_movie_publish_error_rate_parallel", jSONObjectBuild);
        CreativeMonitorExperiment.LJII("anchors_monitoring", new ALambdaS491S0200000_18(this, obj, 278));
    }
}
