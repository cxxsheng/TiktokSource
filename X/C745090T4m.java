package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.wave.core.WaveException;
import com.google.common.base.Throwables;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.autoretry.AutoRetryMob;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseException;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.android.vesdk.VEException;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.File;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0T4m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745090T4m extends C0T6T {
    public InterfaceC744940T3x LJ;
    public C0T5N LJFF;

    public C745090T4m() {
        super(null, PublishNodeTag.COMPILE, 2);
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
        this.LJ = new C0TEP(videoPublishEditModel, creationData).LIZIZ(0);
        Iterator<T> it3 = args.LIZ.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (next3 instanceof C0T5N) {
                if (next3 != null) {
                    this.LJFF = (C0T5N) next3;
                    EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                    InterfaceC744940T3x interfaceC744940T3x2 = this.LJ;
                    if (interfaceC744940T3x2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editModel");
                        interfaceC744940T3x2 = null;
                    }
                    String creationId = interfaceC744940T3x2.getEditContextModel().getCreationId();
                    if (creationId == null) {
                        creationId = "";
                    }
                    Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
                    AutoRetryMob.LIZIZ(creationId, eventJsonBuilderNewBuilder);
                    InterfaceC744940T3x interfaceC744940T3x3 = this.LJ;
                    if (interfaceC744940T3x3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editModel");
                    } else {
                        interfaceC744940T3x = interfaceC744940T3x3;
                    }
                    C745000T4d.LIZ(interfaceC744940T3x, eventJsonBuilderNewBuilder);
                    CreativeMonitorExperiment.LJIIIZ(-1, "aweme_synthesis_error_rate_parallel", eventJsonBuilderNewBuilder.build());
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.ClickPublishWaiter");
    }

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        InterfaceC744940T3x interfaceC744940T3x = this.LJ;
        InterfaceC744940T3x interfaceC744940T3x2 = null;
        if (interfaceC744940T3x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editModel");
            interfaceC744940T3x = null;
        }
        String creationId = interfaceC744940T3x.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
        AutoRetryMob.LIZIZ(creationId, eventJsonBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x3 = this.LJ;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editModel");
            interfaceC744940T3x3 = null;
        }
        C745000T4d.LIZ(interfaceC744940T3x3, eventJsonBuilderNewBuilder);
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        InterfaceC744940T3x interfaceC744940T3x4 = this.LJ;
        if (interfaceC744940T3x4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editModel");
        } else {
            interfaceC744940T3x2 = interfaceC744940T3x4;
        }
        if (interfaceC744940T3x2.isMvThemeVideoType()) {
            CreativeMonitorExperiment.LJIIIZ(-66666, "aweme_mv_edit_error_rate", jSONObjectBuild);
        }
        CreativeMonitorExperiment.LJIIIZ(-66666, "aweme_synthesis_error_rate_parallel", jSONObjectBuild);
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        int retCd;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
        Throwable t2 = error.getT();
        if (t2 instanceof SynthetiseException) {
            retCd = ((SynthetiseException) t2).getCode();
        } else if (t2 instanceof VEException) {
            retCd = ((VEException) t2).getRetCd();
        } else {
            retCd = 10038;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair(BgAudioManagerClient.API_CALLBACK_EXCEPTION, Throwables.getStackTraceAsString(error.getT()));
        C0T5N c0t5n = this.LJFF;
        InterfaceC744940T3x interfaceC744940T3x = null;
        if (c0t5n == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
            c0t5n = null;
        }
        if (c0t5n.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventJsonBuilderNewBuilder.addValuePair("click_publish", str);
        eventJsonBuilderNewBuilder.addValuePair("event", C470910IRy.LIZIZ.LIZ().toString());
        InterfaceC744940T3x interfaceC744940T3x2 = this.LJ;
        if (interfaceC744940T3x2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editModel");
            interfaceC744940T3x2 = null;
        }
        String creationId = interfaceC744940T3x2.getEditContextModel().getCreationId();
        String str3 = "";
        if (creationId == null) {
            creationId = "";
        }
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
        AutoRetryMob.LIZIZ(creationId, eventJsonBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x3 = this.LJ;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editModel");
            interfaceC744940T3x3 = null;
        }
        C745000T4d.LIZ(interfaceC744940T3x3, eventJsonBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x4 = this.LJ;
        if (interfaceC744940T3x4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editModel");
            interfaceC744940T3x4 = null;
        }
        if (interfaceC744940T3x4.isMvThemeVideoType()) {
            InterfaceC744940T3x interfaceC744940T3x5 = this.LJ;
            if (interfaceC744940T3x5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editModel");
            } else {
                interfaceC744940T3x = interfaceC744940T3x5;
            }
            AVUploadMiscInfoStruct aVUploadMiscInfoStructOl = interfaceC744940T3x.ol();
            if (aVUploadMiscInfoStructOl != null && (str2 = aVUploadMiscInfoStructOl.mvThemeId) != null) {
                str3 = str2;
            }
            eventJsonBuilderNewBuilder.addValuePair("mv_id", str3);
            CreativeMonitorExperiment.LJIIIZ(retCd, "aweme_mv_edit_error_rate", eventJsonBuilderNewBuilder.build());
        }
        CreativeMonitorExperiment.LJIIIZ(retCd, "aweme_synthesis_error_rate_parallel", eventJsonBuilderNewBuilder.build());
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.SynthetiseResult");
        SynthetiseResult synthetiseResult = (SynthetiseResult) obj;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        C0T5N c0t5n = this.LJFF;
        InterfaceC744940T3x interfaceC744940T3x = null;
        if (c0t5n == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
            c0t5n = null;
        }
        if (c0t5n.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventJsonBuilderNewBuilder.addValuePair("click_publish", str);
        eventJsonBuilderNewBuilder.addValuePair("is_fast_import", Boolean.valueOf(synthetiseResult.isFastImport));
        eventJsonBuilderNewBuilder.addValuePair("tab_name", synthetiseResult.getTabName());
        eventJsonBuilderNewBuilder.addValuePair("support_max_resolution", synthetiseResult.fastImportResolution);
        eventJsonBuilderNewBuilder.addValuePair("is_new_framework", Boolean.valueOf(synthetiseResult.isNewFramework));
        eventJsonBuilderNewBuilder.addValuePair("has_subtitle", Boolean.valueOf(synthetiseResult.hasSubtitle));
        InterfaceC744940T3x interfaceC744940T3x2 = this.LJ;
        if (interfaceC744940T3x2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editModel");
            interfaceC744940T3x2 = null;
        }
        String creationId = interfaceC744940T3x2.getEditContextModel().getCreationId();
        String str3 = "";
        if (creationId == null) {
            creationId = "";
        }
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
        AutoRetryMob.LIZIZ(creationId, eventJsonBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x3 = this.LJ;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editModel");
            interfaceC744940T3x3 = null;
        }
        C745000T4d.LIZ(interfaceC744940T3x3, eventJsonBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x4 = this.LJ;
        if (interfaceC744940T3x4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editModel");
            interfaceC744940T3x4 = null;
        }
        if (new File(interfaceC744940T3x4.Uo()).exists()) {
            InterfaceC744940T3x interfaceC744940T3x5 = this.LJ;
            if (interfaceC744940T3x5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editModel");
                interfaceC744940T3x5 = null;
            }
            eventJsonBuilderNewBuilder.addValuePair("speed", Float.valueOf(interfaceC744940T3x5.getVideoLength() / i));
            eventJsonBuilderNewBuilder.addValuePair("duration", Integer.valueOf(i));
        }
        InterfaceC744940T3x interfaceC744940T3x6 = this.LJ;
        if (interfaceC744940T3x6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editModel");
            interfaceC744940T3x6 = null;
        }
        if (interfaceC744940T3x6.isMvThemeVideoType()) {
            InterfaceC744940T3x interfaceC744940T3x7 = this.LJ;
            if (interfaceC744940T3x7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editModel");
            } else {
                interfaceC744940T3x = interfaceC744940T3x7;
            }
            AVUploadMiscInfoStruct aVUploadMiscInfoStructOl = interfaceC744940T3x.ol();
            if (aVUploadMiscInfoStructOl != null && (str2 = aVUploadMiscInfoStructOl.mvThemeId) != null) {
                str3 = str2;
            }
            eventJsonBuilderNewBuilder.addValuePair("mv_id", str3);
            CreativeMonitorExperiment.LJIIIZ(0, "aweme_mv_edit_error_rate", eventJsonBuilderNewBuilder.build());
        }
        CreativeMonitorExperiment.LJIIIZ(0, "aweme_synthesis_error_rate_parallel", eventJsonBuilderNewBuilder.build());
    }
}
