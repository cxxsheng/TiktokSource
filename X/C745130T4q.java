package X;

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
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0T4q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745130T4q extends C0T6T {
    public int LJ;
    public InterfaceC744940T3x LJFF;

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    public C745130T4q() {
        super(null, PublishNodeTag.AUTH_KEY, 2);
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
        this.LJFF = interfaceC744940T3xLIZIZ;
        if (interfaceC744940T3xLIZIZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3xLIZIZ = null;
        }
        this.LJ = SynthesisSettingsResolverKt.LJFF(interfaceC744940T3xLIZIZ);
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("is_hd_video", Integer.valueOf(this.LJ));
        InterfaceC744940T3x interfaceC744940T3x2 = this.LJFF;
        if (interfaceC744940T3x2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x2 = null;
        }
        String creationId = interfaceC744940T3x2.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
        AutoRetryMob.LIZIZ(creationId, eventJsonBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x3 = this.LJFF;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
        } else {
            interfaceC744940T3x = interfaceC744940T3x3;
        }
        C744990T4c.LIZ(interfaceC744940T3x, eventJsonBuilderNewBuilder);
        CreativeMonitorExperiment.LJIIIZ(-1, "aweme_movie_publish_error_rate_parallel", eventJsonBuilderNewBuilder.build());
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
        String stackTraceAsString = Throwables.getStackTraceAsString(error.getT());
        String strLIZ = C771520U8d.LIZ(error.getT());
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair(BgAudioManagerClient.API_CALLBACK_EXCEPTION, stackTraceAsString);
        eventJsonBuilderNewBuilder.addValuePair("server_log_id", strLIZ);
        InterfaceC744940T3x interfaceC744940T3x = this.LJFF;
        InterfaceC744940T3x interfaceC744940T3x2 = null;
        if (interfaceC744940T3x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x = null;
        }
        String creationId = interfaceC744940T3x.getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
        AutoRetryMob.LIZIZ(creationId, eventJsonBuilderNewBuilder);
        CreativeMonitorExperiment.LJIIIZ(1, "fetch_upload_parameters_error_parallel", eventJsonBuilderNewBuilder.build());
        int i3 = 11;
        if (!(error.getT() instanceof ApiServerException) && !NetUtils.LIZJ(C2317371Fga.LIZ)) {
            i3 = 110000;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder2.addValuePair(BgAudioManagerClient.API_CALLBACK_EXCEPTION, stackTraceAsString);
        InterfaceC744940T3x interfaceC744940T3x3 = this.LJFF;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x3 = null;
        }
        String creationId2 = interfaceC744940T3x3.getEditContextModel().getCreationId();
        if (creationId2 != null) {
            str = creationId2;
        }
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder2);
        AutoRetryMob.LIZIZ(str, eventJsonBuilderNewBuilder2);
        InterfaceC744940T3x interfaceC744940T3x4 = this.LJFF;
        if (interfaceC744940T3x4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
        } else {
            interfaceC744940T3x2 = interfaceC744940T3x4;
        }
        C744990T4c.LIZ(interfaceC744940T3x2, eventJsonBuilderNewBuilder2);
        eventJsonBuilderNewBuilder2.addValuePair("is_hd_video", Integer.valueOf(this.LJ));
        CreativeMonitorExperiment.LJIIIZ(i3, "aweme_movie_publish_error_rate_parallel", eventJsonBuilderNewBuilder2.build());
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        InterfaceC744940T3x interfaceC744940T3x = this.LJFF;
        if (interfaceC744940T3x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x = null;
        }
        String creationId = interfaceC744940T3x.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
        AutoRetryMob.LIZIZ(creationId, eventJsonBuilderNewBuilder);
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        CreativeMonitorExperiment.LJIIIZ(0, "fetch_upload_parameters_error_parallel", jSONObjectBuild);
    }
}
