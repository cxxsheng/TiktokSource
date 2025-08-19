package X;

import com.bytedance.common.profilesdk.ProfileManager;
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
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import dmt.av.video.SynthesisSettingsResolverKt;
import java.io.File;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0T4l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745080T4l extends C0T6T {
    public final Object LJ;
    public InterfaceC744940T3x LJFF;
    public C0T5N LJI;
    public C0T40 LJII;

    public /* synthetic */ C745080T4l() {
        this(PublishNodeTag.UPLOAD);
    }

    public C745080T4l(Object obj) {
        super(obj, CollectionsKt__CollectionsJVMKt.listOf(PublishNodeTag.COMPILE));
        this.LJ = obj;
    }

    @Override // X.C0T6T
    public final void LIZLLL(Object sourceTag, C0T42 args) {
        CreationData creationData;
        Object next;
        Object next2;
        VideoPublishEditModel videoPublishEditModel;
        Object next3;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            creationData = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0T40)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0T40)) {
            next = null;
        }
        C0T40 c0t40 = (C0T40) next;
        this.LJII = c0t40;
        if (C744990T4c.LIZJ(c0t40, this.LJ)) {
            return;
        }
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0T41) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0T41)) {
            next2 = null;
        }
        C0T41 c0t41 = (C0T41) next2;
        if (c0t41 != null) {
            videoPublishEditModel = c0t41.LIZ;
        } else {
            videoPublishEditModel = null;
        }
        Iterator<T> it3 = args.LIZ.iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof C744950T3y) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof C744950T3y)) {
            next3 = null;
        }
        C744950T3y c744950T3y = (C744950T3y) next3;
        if (c744950T3y != null) {
            creationData = c744950T3y.LIZ;
        }
        this.LJFF = new C0TEP(videoPublishEditModel, creationData).LIZIZ(0);
        Iterator<T> it4 = args.LIZ.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next4 = it4.next();
            if (next4 instanceof PublishModel) {
                if (next4 != null) {
                    Iterator<T> it5 = args.LIZ.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        Object next5 = it5.next();
                        if (next5 instanceof C0T5N) {
                            if (next5 != null) {
                                this.LJI = (C0T5N) next5;
                                Iterator<T> it6 = args.LIZ.iterator();
                                while (true) {
                                    if (!it6.hasNext()) {
                                        break;
                                    }
                                    Object next6 = it6.next();
                                    if (next6 instanceof C745140T4r) {
                                        if (next6 != null) {
                                            return;
                                        }
                                    }
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishId");
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.ClickPublishWaiter");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.PublishModel");
    }

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
        if (this.LJFF == null) {
            return;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        InterfaceC744940T3x interfaceC744940T3x = this.LJFF;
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
        InterfaceC744940T3x interfaceC744940T3x3 = this.LJFF;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x3 = null;
        }
        C745000T4d.LIZ(interfaceC744940T3x3, eventJsonBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x4 = this.LJFF;
        if (interfaceC744940T3x4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
        } else {
            interfaceC744940T3x2 = interfaceC744940T3x4;
        }
        C744990T4c.LIZ(interfaceC744940T3x2, eventJsonBuilderNewBuilder);
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        CreativeMonitorExperiment.LJIIIZ(-39993, "upload_error_parallel", jSONObjectBuild);
        CreativeMonitorExperiment.LJIIIZ(-39993, "aweme_movie_publish_error_rate_parallel", jSONObjectBuild);
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        int errorCode;
        String str;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
        C753890Tay c753890Tay = UploadException.Companion;
        Throwable t2 = error.getT();
        c753890Tay.getClass();
        Intrinsics.checkNotNullParameter(t2, "t");
        if (!(t2 instanceof ApiServerException) && !NetUtils.LIZJ(C2317371Fga.LIZ)) {
            errorCode = 120000;
        } else {
            errorCode = 12;
        }
        if (t2 instanceof UploadException) {
            UploadException uploadException = (UploadException) t2;
            if (uploadException.getErrorCode() != 0) {
                errorCode = uploadException.getErrorCode();
            }
        }
        String stackTraceAsString = Throwables.getStackTraceAsString(error.getT());
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Publisher UploadFailed: ");
        sb.append(stackTraceAsString);
        C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair(BgAudioManagerClient.API_CALLBACK_EXCEPTION, stackTraceAsString);
        C0T5N c0t5n = this.LJI;
        InterfaceC744940T3x interfaceC744940T3x = null;
        if (c0t5n == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
            c0t5n = null;
        }
        boolean z = c0t5n.LIZ;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventJsonBuilderNewBuilder.addValuePair("click_publish", str);
        InterfaceC744940T3x interfaceC744940T3x2 = this.LJFF;
        if (interfaceC744940T3x2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x2 = null;
        }
        String creationId = interfaceC744940T3x2.getEditContextModel().getCreationId();
        String str3 = "";
        if (creationId == null) {
            creationId = "";
        }
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
        AutoRetryMob.LIZIZ(creationId, eventJsonBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x3 = this.LJFF;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x3 = null;
        }
        C745000T4d.LIZ(interfaceC744940T3x3, eventJsonBuilderNewBuilder);
        CreativeMonitorExperiment.LJIIIZ(errorCode, "upload_error_parallel", eventJsonBuilderNewBuilder.build());
        EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder2.addValuePair(BgAudioManagerClient.API_CALLBACK_EXCEPTION, stackTraceAsString);
        InterfaceC744940T3x interfaceC744940T3x4 = this.LJFF;
        if (interfaceC744940T3x4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x4 = null;
        }
        eventJsonBuilderNewBuilder2.addValuePair("is_hd_video", Integer.valueOf(SynthesisSettingsResolverKt.LJFF(interfaceC744940T3x4)));
        C0T5N c0t5n2 = this.LJI;
        if (c0t5n2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
            c0t5n2 = null;
        }
        if (!c0t5n2.LIZ) {
            str2 = "0";
        }
        eventJsonBuilderNewBuilder2.addValuePair("click_publish", str2);
        InterfaceC744940T3x interfaceC744940T3x5 = this.LJFF;
        if (interfaceC744940T3x5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x5 = null;
        }
        String creationId2 = interfaceC744940T3x5.getEditContextModel().getCreationId();
        if (creationId2 != null) {
            str3 = creationId2;
        }
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder2);
        AutoRetryMob.LIZIZ(str3, eventJsonBuilderNewBuilder2);
        InterfaceC744940T3x interfaceC744940T3x6 = this.LJFF;
        if (interfaceC744940T3x6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x6 = null;
        }
        C745000T4d.LIZ(interfaceC744940T3x6, eventJsonBuilderNewBuilder2);
        InterfaceC744940T3x interfaceC744940T3x7 = this.LJFF;
        if (interfaceC744940T3x7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
        } else {
            interfaceC744940T3x = interfaceC744940T3x7;
        }
        C744990T4c.LIZ(interfaceC744940T3x, eventJsonBuilderNewBuilder2);
        CreativeMonitorExperiment.LJIIIZ(errorCode, "aweme_movie_publish_error_rate_parallel", eventJsonBuilderNewBuilder2.build());
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        if (C744990T4c.LIZJ(this.LJII, this.LJ)) {
            return;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        C0T5N c0t5n = this.LJI;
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
        InterfaceC744940T3x interfaceC744940T3x2 = this.LJFF;
        if (interfaceC744940T3x2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x2 = null;
        }
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
        C745000T4d.LIZ(interfaceC744940T3x2, eventJsonBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x3 = this.LJFF;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x3 = null;
        }
        String creationId = interfaceC744940T3x3.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
        AutoRetryMob.LIZIZ(creationId, eventJsonBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x4 = this.LJFF;
        if (interfaceC744940T3x4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x4 = null;
        }
        if (new File(interfaceC744940T3x4.Uo()).exists()) {
            InterfaceC744940T3x interfaceC744940T3x5 = this.LJFF;
            if (interfaceC744940T3x5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            } else {
                interfaceC744940T3x = interfaceC744940T3x5;
            }
            eventJsonBuilderNewBuilder.addValuePair("speed", Float.valueOf(new File(interfaceC744940T3x.Uo()).length() / i));
            eventJsonBuilderNewBuilder.addValuePair("duration", Integer.valueOf(i));
        }
        CreativeMonitorExperiment.LJIIIZ(0, "upload_error_parallel", eventJsonBuilderNewBuilder.build());
    }
}
