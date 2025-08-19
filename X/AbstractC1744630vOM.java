package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.MultimediaSendLogger;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.RetryUploadItemCenter;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vOM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1744630vOM extends AbstractC1744640vON {
    public abstract InterfaceC558370LoO LJFF();

    /* JADX WARN: Type inference failed for: r2v3, types: [X.0vOc] */
    public final C1744790vOc LJII() {
        C1744520vOB c1744520vOB;
        try {
            IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
            IMLog2.LJIIJ(iMModuleTag, "uploadAndDoAction start ", null);
            C1744480vO7 c1744480vO7 = this.LIZ.LIZ;
            if ((c1744480vO7 instanceof C1744520vOB) && (c1744520vOB = (C1744520vOB) c1744480vO7) != null) {
                ImResCacheModel imResCacheModelLJ = LJ(c1744520vOB);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uploadAndDoAction cacheModel ");
                sb.append(imResCacheModelLJ);
                sb.append(' ');
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                InterfaceC1745080vP5 action = getAction();
                this.LIZJ = action;
                if (imResCacheModelLJ != null) {
                    MultimediaSendLogger multimediaSendLogger = MultimediaSendLogger.LIZ;
                    C1744590vOI c1744590vOI = new C1744590vOI(this.LIZ);
                    multimediaSendLogger.getClass();
                    MultimediaSendLogger.LIZJ(c1744590vOI);
                    C1737420vCj c1737420vCj = this.LIZ.LIZIZ;
                    Intrinsics.checkNotNull(c1737420vCj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.MessageActionParams");
                    ((C1737400vCh) c1737420vCj).LIZ = true;
                    C1744830vOg c1744830vOg = new C1744830vOg();
                    c1744830vOg.LIZ = true;
                    c1744830vOg.LIZLLL = false;
                    c1744830vOg.LJFF = imResCacheModelLJ;
                    LJI(c1744830vOg);
                    action.LIZIZ(this.LIZ);
                    return null;
                }
                IMLog2.LJIIJ(iMModuleTag, "uploadAndDoAction concurrent start", null);
                final InterfaceC1745090vP6 interfaceC1745090vP6LIZ = LIZ();
                final InterfaceC558370LoO interfaceC558370LoOLJFF = LJFF();
                final C1744610vOK c1744610vOK = this.LIZ;
                ?? r2 = new C1744820vOf(interfaceC1745090vP6LIZ, interfaceC558370LoOLJFF, c1744610vOK) { // from class: X.0vOc
                    public CallbackRunnable _d_p;
                    public final InterfaceC1745090vP6 h;
                    public final InterfaceC558370LoO i;
                    public final C1744610vOK j;

                    public final int hashCode() {
                        String str = this.a;
                        if (str != null) {
                            return str.hashCode();
                        }
                        return super.hashCode();
                    }

                    @Override // X.RunnableC1744890vOm, java.lang.Runnable
                    public final void run() {
                        IMModuleTag iMModuleTag2 = IMModuleTag.NEW_IM_MEDIA_SEND;
                        IMLog2.LJIIJ(iMModuleTag2, "CommonFileUploadItem start", null);
                        this.j.LIZ.getClass();
                        if (Boolean.valueOf(this.c).booleanValue()) {
                            InterfaceC558370LoO interfaceC558370LoO = this.f;
                            C558610Lom c558610Lom = new C558610Lom(3);
                            c558610Lom.LIZ(-19L);
                            C558620Lon c558620Lon = c558610Lom.LIZ;
                            c558620Lon.LIZLLL = "doRealUpload";
                            interfaceC558370LoO.LIZJ(c558620Lon);
                            IMLog2.LJIIJ(iMModuleTag2, "isCancel", null);
                            return;
                        }
                        IMLog2.LJIIJ(iMModuleTag2, "CommonFileUploadItem start uploadFile", null);
                        this.h.LIZ(this.j, this.i);
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C1744790vOc)) {
                            return false;
                        }
                        return Intrinsics.areEqual(this.a, ((RunnableC1744890vOm) obj).a);
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1745090vP6LIZ, "fileUploader");
                        Intrinsics.checkNotNullParameter(interfaceC558370LoOLJFF, "fileUploadCallback");
                        Intrinsics.checkNotNullParameter(c1744610vOK, "uploadContext");
                        this.h = interfaceC1745090vP6LIZ;
                        this.i = interfaceC558370LoOLJFF;
                        this.j = c1744610vOK;
                        String taskKey = UUID.randomUUID().toString();
                        this.a = taskKey;
                        C1744480vO7 c1744480vO72 = c1744610vOK.LIZ;
                        Intrinsics.checkNotNullExpressionValue(taskKey, "taskKey");
                        c1744480vO72.getClass();
                        c1744480vO72.LIZ = taskKey;
                        IMModuleTag iMModuleTag2 = IMModuleTag.NEW_IM_MEDIA_SEND;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("CommonFileUploadItem --+++-uniqueTaskId ");
                        sb2.append(this.a);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    }
                };
                this.LIZIZ = r2;
                C1744610vOK c1744610vOK2 = this.LIZ;
                c1744610vOK2.getClass();
                action.LIZIZ(c1744610vOK2);
                return r2;
            }
            IMLog2.LJIIJ(iMModuleTag, "uploadAndDoAction check your media params ", null);
            C559630LqQ.LJFF("check your media params uploadInputParams", false, false, false, 14);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.re.abs109", "upanddoact", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag2 = IMModuleTag.NEW_IM_MEDIA_SEND;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("uploadAndDoAction error ");
            sb2.append(e);
            sb2.append(' ');
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("uploadAndDoAction error ");
            sb3.append(e);
            C559630LqQ.LJFF(StringBuilderCache.release(sb3), false, false, false, 14);
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1744630vOM(C1744610vOK uploadContext) {
        super(uploadContext);
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
    }

    public final void LJI(C1744830vOg uploadResultParams) {
        Intrinsics.checkNotNullParameter(uploadResultParams, "uploadResultParams");
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        IMLog2.LJIIJ(iMModuleTag, "onUploadComplete ", null);
        IMLog2.LJIIJ(iMModuleTag, "AbsMediaUploadSendMessage onUploadComplete", null);
        final C1744610vOK c1744610vOK = this.LIZ;
        C1745040vP1 c1745040vP1 = c1744610vOK.LIZJ;
        if (c1745040vP1 == null) {
            c1745040vP1 = new C1745040vP1();
        }
        c1745040vP1.LIZ = uploadResultParams;
        c1744610vOK.LIZJ = c1745040vP1;
        MultimediaSendLogger multimediaSendLogger = MultimediaSendLogger.LIZ;
        AbstractC1744530vOC abstractC1744530vOC = new AbstractC1744530vOC(c1744610vOK) { // from class: X.0vOH
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("uploaded", c1744610vOK);
                Intrinsics.checkNotNullParameter(c1744610vOK, "uploadContext");
            }
        };
        multimediaSendLogger.getClass();
        MultimediaSendLogger.LIZJ(abstractC1744530vOC);
        C1744790vOc c1744790vOc = this.LIZIZ;
        if (c1744790vOc != null) {
            c1744790vOc.LJIILIIL();
            RetryUploadItemCenter.LJIIIZ(c1744790vOc);
        }
        LIZIZ();
    }

    public static ImResCacheModel LJ(C1744520vOB c1744520vOB) {
        boolean z;
        String str = c1744520vOB.LJIIIZ;
        if (str == null) {
            str = "";
        }
        C1744490vO8 c1744490vO8 = c1744520vOB.LJIILLIIL;
        if (c1744490vO8 != null) {
            z = c1744490vO8.LJ;
        } else {
            z = false;
        }
        int i = c1744520vOB.LJIIL;
        boolean z2 = c1744520vOB.LJIIJJI;
        if (!TextUtils.isEmpty(str) && z2) {
            if (c1744520vOB.LJIIJ) {
                IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "getImResCacheModel is live photo", null);
                return null;
            }
            ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
            ImResCacheModel imResCacheModelLIZJ = C525130Kbs.LIZJ(i, Boolean.valueOf(z), str);
            if (imResCacheModelLIZJ == null || !imResCacheModelLIZJ.isValid()) {
                return null;
            }
            return imResCacheModelLIZJ;
        }
        IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "getImResCacheModel invalid params", null);
        return null;
    }
}
