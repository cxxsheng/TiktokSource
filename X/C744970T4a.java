package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseException;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.upload.PublishDiskMonitor;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C744970T4a extends C0T5U {
    public InterfaceC744940T3x LIZLLL;
    public PublishModel LJ;
    public C0T5N LJFF;
    public C745140T4r LJI;

    public C744970T4a() {
        super(PublishNodeTag.COMPILE, 2);
    }

    @Override // X.C0T5U
    public final void LIZ(C0T4Y fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        C744980T4b.LJFF(fields);
        InterfaceC744940T3x interfaceC744940T3x = this.LIZLLL;
        C0T5N c0t5n = null;
        if (interfaceC744940T3x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x = null;
        }
        PublishModel publishModel = this.LJ;
        if (publishModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel = null;
        }
        C745140T4r c745140T4r = this.LJI;
        if (c745140T4r == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishId");
            c745140T4r = null;
        }
        C0T5N c0t5n2 = this.LJFF;
        if (c0t5n2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
        } else {
            c0t5n = c0t5n2;
        }
        C744980T4b.LJ(fields, interfaceC744940T3x, publishModel, c745140T4r, c0t5n);
        C744980T4b.LIZLLL(fields);
    }

    @Override // X.C0T5U
    public final void LIZLLL(C0T4Y fields, Object nodeTag, WaveException error) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(error, "error");
        Throwable t2 = error.getT();
        if (t2 instanceof SynthetiseException) {
            SynthetiseException synthetiseException = (SynthetiseException) t2;
            if (synthetiseException.getResult() != null) {
                SynthetiseResult result = synthetiseException.getResult();
                Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                C744980T4b.LIZIZ(fields, result);
            }
        }
    }

    @Override // X.C0T5U
    public final void LJFF(C0T4Y fields, Object nodeTag, C0T42 args) {
        InterfaceC744940T3x interfaceC744940T3x;
        Object next;
        VideoPublishEditModel videoPublishEditModel;
        Object next2;
        CreationData creationData;
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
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
        this.LIZLLL = new C0TEP(videoPublishEditModel, creationData).LIZIZ(0);
        Iterator<T> it3 = args.LIZ.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (next3 instanceof PublishModel) {
                if (next3 != null) {
                    this.LJ = (PublishModel) next3;
                    Iterator<T> it4 = args.LIZ.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        Object next4 = it4.next();
                        if (next4 instanceof C0T5N) {
                            if (next4 != null) {
                                this.LJFF = (C0T5N) next4;
                                Iterator<T> it5 = args.LIZ.iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        break;
                                    }
                                    Object next5 = it5.next();
                                    if (next5 instanceof C745140T4r) {
                                        if (next5 != null) {
                                            this.LJI = (C745140T4r) next5;
                                            PublishModel publishModel = this.LJ;
                                            if (publishModel == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("publishModel");
                                                publishModel = null;
                                            }
                                            String creationId = publishModel.getCreationId();
                                            InterfaceC744940T3x interfaceC744940T3x2 = this.LIZLLL;
                                            if (interfaceC744940T3x2 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                                            } else {
                                                interfaceC744940T3x = interfaceC744940T3x2;
                                            }
                                            PublishDiskMonitor.LJFF(creationId, interfaceC744940T3x.getContentType());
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

    @Override // X.C0T5U
    public final void LJI(C0T4Y fields, Object nodeTag, Object obj, int i) {
        boolean z;
        int size;
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.SynthetiseResult");
        SynthetiseResult synthetiseResult = (SynthetiseResult) obj;
        if (synthetiseResult.audioLength - synthetiseResult.videoLength > 3000.0f) {
            z = true;
        } else {
            z = false;
        }
        fields.LJ("compile_lost_video", z);
        ArrayList<String> skipFrameLogList = synthetiseResult.getSkipFrameLogList();
        if (skipFrameLogList != null) {
            size = skipFrameLogList.size();
        } else {
            size = -1;
        }
        fields.LIZ(size, "compile_skip_frame");
        PublishModel publishModel = this.LJ;
        if (publishModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel = null;
        }
        int publishType = publishModel.getPublishType();
        if (publishType == 0 || publishType == 7) {
            InterfaceC744940T3x interfaceC744940T3x = this.LIZLLL;
            if (interfaceC744940T3x == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x = null;
            }
            fields.LIZIZ(C0T4X.LIZ(interfaceC744940T3x) / i, "speed");
            InterfaceC744940T3x interfaceC744940T3x2 = this.LIZLLL;
            if (interfaceC744940T3x2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x2 = null;
            }
            C744980T4b.LIZ(fields, interfaceC744940T3x2);
            InterfaceC744940T3x interfaceC744940T3x3 = this.LIZLLL;
            if (interfaceC744940T3x3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x3 = null;
            }
            C744980T4b.LIZJ(fields, interfaceC744940T3x3);
            C744980T4b.LIZIZ(fields, synthetiseResult);
            StringBuilder sb = StringBuilderCache.get();
            InterfaceC744940T3x interfaceC744940T3x4 = this.LIZLLL;
            if (interfaceC744940T3x4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x4 = null;
            }
            sb.append(interfaceC744940T3x4.lf());
            sb.append('*');
            InterfaceC744940T3x interfaceC744940T3x5 = this.LIZLLL;
            if (interfaceC744940T3x5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x5 = null;
            }
            sb.append(interfaceC744940T3x5.LJIIIZ());
            fields.LIZLLL("watermark_resolution", StringBuilderCache.release(sb));
            InterfaceC744940T3x interfaceC744940T3x6 = this.LIZLLL;
            if (interfaceC744940T3x6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x6 = null;
            }
            long jLIZ = C0T4X.LIZ(interfaceC744940T3x6);
            InterfaceC744940T3x interfaceC744940T3x7 = this.LIZLLL;
            if (interfaceC744940T3x7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x7 = null;
            }
            if (FileUtils.LIZJ(interfaceC744940T3x7.hn())) {
                InterfaceC744940T3x interfaceC744940T3x8 = this.LIZLLL;
                if (interfaceC744940T3x8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                    interfaceC744940T3x8 = null;
                }
                jLIZ += new File(interfaceC744940T3x8.hn()).length();
            }
            InterfaceC744940T3x interfaceC744940T3x9 = this.LIZLLL;
            if (interfaceC744940T3x9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x9 = null;
            }
            if (FileUtils.LIZJ(interfaceC744940T3x9.Bo())) {
                InterfaceC744940T3x interfaceC744940T3x10 = this.LIZLLL;
                if (interfaceC744940T3x10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                    interfaceC744940T3x10 = null;
                }
                jLIZ += new File(interfaceC744940T3x10.Bo()).length();
            }
            PublishModel publishModel2 = this.LJ;
            if (publishModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishModel");
                publishModel2 = null;
            }
            PublishDiskMonitor.LJ(jLIZ, publishModel2.getCreationId());
            C745020T4f c745020T4f = PublishDiskMonitor.LIZ;
            if (c745020T4f != null && c745020T4f.LJII) {
                float f = c745020T4f.LIZJ;
                C745010T4e c745010T4e = new C745010T4e(f, f - c745020T4f.LJ, c745020T4f.toString());
                fields.LIZ((int) c745010T4e.LIZ, "init_available_size_mb");
                fields.LIZ((int) c745010T4e.LIZIZ, "max_publish_usage_mb");
                fields.LIZLLL("available_size_detail", c745010T4e.LIZJ);
            }
        }
    }
}
