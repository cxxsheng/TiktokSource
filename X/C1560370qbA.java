package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.utils.GeckoExecutors;
import com.bytedance.iesgurd.meta.PrepareMeta;
import com.bytedance.iesgurd.update.ErrorCode;
import com.bytedance.iesgurd.update.UpdateException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.MetaBox;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0qbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560370qbA {
    public PrepareMeta LIZ;
    public C1560440qbH LIZIZ;
    public File LIZJ;
    public GeckoUpdateListener LIZLLL;
    public long LJ;
    public final C1559740qa9 LJFF;

    public final void LIZ() {
        try {
            try {
                try {
                    PrepareMeta prepareMeta = this.LIZ;
                    if (prepareMeta == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(MetaBox.TYPE);
                    }
                    new C1560450qbI(prepareMeta, this.LJFF).LIZLLL();
                    PrepareMeta prepareMeta2 = this.LIZ;
                    if (prepareMeta2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(MetaBox.TYPE);
                    }
                    InterfaceC1560510qbO updateBuffer = prepareMeta2.getUpdateBuffer();
                    if (updateBuffer != null) {
                        updateBuffer.release();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    PrepareMeta prepareMeta3 = this.LIZ;
                    if (prepareMeta3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(MetaBox.TYPE);
                    }
                    sb.append(prepareMeta3);
                    sb.append("]update success");
                    GeckoLogger.LIZ(StringBuilderCache.release(sb));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C1560440qbH c1560440qbH = this.LIZIZ;
                    if (c1560440qbH == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("model");
                    }
                    c1560440qbH.LIZ = true;
                    C1560440qbH c1560440qbH2 = this.LIZIZ;
                    if (c1560440qbH2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("model");
                    }
                    c1560440qbH2.LIZIZ = jCurrentTimeMillis - this.LJ;
                    C1560440qbH c1560440qbH3 = this.LIZIZ;
                    if (c1560440qbH3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("model");
                    }
                    PrepareMeta prepareMeta4 = this.LIZ;
                    if (prepareMeta4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(MetaBox.TYPE);
                    }
                    C1560560qbT c1560560qbTLIZ = c1560440qbH3.LIZ(prepareMeta4.getUpdateWithPatch());
                    c1560560qbTLIZ.LIZ = true;
                    C1560440qbH c1560440qbH4 = this.LIZIZ;
                    if (c1560440qbH4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("model");
                    }
                    c1560440qbH4.LIZJ = jCurrentTimeMillis - c1560560qbTLIZ.LJFF;
                    PrepareMeta prepareMeta5 = this.LIZ;
                    if (prepareMeta5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(MetaBox.TYPE);
                    }
                    prepareMeta5.upload();
                    PrepareMeta prepareMeta6 = this.LIZ;
                    if (prepareMeta6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(MetaBox.TYPE);
                    }
                    GeckoExecutors.LIZ().execute(new RunnableC1559750qaA(this, prepareMeta6));
                } catch (UpdateException e) {
                    CatcherTrace.reportThrowable(e, "c.b.iesgurd.upd.Updater", "dow", "com/bytedance/iesgurd/update/UpdateException", ProfileManager.VERSION);
                    LIZJ(e);
                    PrepareMeta prepareMeta7 = this.LIZ;
                    if (prepareMeta7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(MetaBox.TYPE);
                    }
                    InterfaceC1560510qbO updateBuffer2 = prepareMeta7.getUpdateBuffer();
                    if (updateBuffer2 != null) {
                        updateBuffer2.release();
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.iesgurd.upd.Updater", "dow", "java/lang/Throwable", ProfileManager.VERSION);
                ErrorCode errorCode = ErrorCode.UNEXPECTED;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unexpected exception: ");
                sb2.append(th.getStackTrace());
                LIZJ(new UpdateException(errorCode, StringBuilderCache.release(sb2)));
                PrepareMeta prepareMeta8 = this.LIZ;
                if (prepareMeta8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(MetaBox.TYPE);
                }
                InterfaceC1560510qbO updateBuffer3 = prepareMeta8.getUpdateBuffer();
                if (updateBuffer3 != null) {
                    updateBuffer3.release();
                }
            }
        } catch (Throwable th2) {
            PrepareMeta prepareMeta9 = this.LIZ;
            if (prepareMeta9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MetaBox.TYPE);
            }
            InterfaceC1560510qbO updateBuffer4 = prepareMeta9.getUpdateBuffer();
            if (updateBuffer4 != null) {
                updateBuffer4.release();
            }
            throw th2;
        }
    }

    public final void LIZJ(UpdateException updateException) throws JSONException {
        C1560440qbH c1560440qbH = this.LIZIZ;
        if (c1560440qbH == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
        }
        PrepareMeta prepareMeta = this.LIZ;
        if (prepareMeta == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MetaBox.TYPE);
        }
        C1560560qbT c1560560qbTLIZ = c1560440qbH.LIZ(prepareMeta.getUpdateWithPatch());
        c1560560qbTLIZ.LIZ = false;
        c1560560qbTLIZ.LIZIZ = updateException.getCode();
        c1560560qbTLIZ.LIZJ = updateException.getMessage();
        PrepareMeta prepareMeta2 = this.LIZ;
        if (prepareMeta2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MetaBox.TYPE);
        }
        if (prepareMeta2.getUpdateWithPatch()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            PrepareMeta prepareMeta3 = this.LIZ;
            if (prepareMeta3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MetaBox.TYPE);
            }
            sb.append(prepareMeta3);
            sb.append("]update failed, fallback to full: ");
            sb.append(updateException.getMessage());
            GeckoLogger.LIZ(StringBuilderCache.release(sb));
            PrepareMeta prepareMeta4 = this.LIZ;
            if (prepareMeta4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MetaBox.TYPE);
            }
            prepareMeta4.setUpdateWithPatch(false);
            LIZ();
            return;
        }
        C1560440qbH c1560440qbH2 = this.LIZIZ;
        if (c1560440qbH2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
        }
        c1560440qbH2.LIZLLL = 0L;
        c1560440qbH2.LJFF = 0L;
        c1560440qbH2.LJI = 0L;
        c1560440qbH2.LJII = 0L;
        c1560440qbH2.LJIIIIZZ = 0L;
        c1560440qbH2.LJIIIZ = 0L;
        C1560440qbH c1560440qbH3 = this.LIZIZ;
        if (c1560440qbH3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
        }
        c1560440qbH3.LIZ = false;
        PrepareMeta prepareMeta5 = this.LIZ;
        if (prepareMeta5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MetaBox.TYPE);
        }
        prepareMeta5.upload();
        PrepareMeta prepareMeta6 = this.LIZ;
        if (prepareMeta6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MetaBox.TYPE);
        }
        String message = updateException.getMessage();
        if (message == null) {
            Intrinsics.throwNpe();
        }
        LIZIZ(prepareMeta6, message);
    }

    public C1560370qbA(PrepareMeta prepareMeta, C1559740qa9 c1559740qa9) {
        this.LJFF = c1559740qa9;
    }

    public final void LIZIZ(final PrepareMeta prepareMeta, final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(prepareMeta);
        sb.append("]update failed: ");
        sb.append(str);
        GeckoLogger.LJFF(StringBuilderCache.release(sb));
        GeckoExecutors.LIZ().execute(new Runnable() { // from class: X.0qaB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    RuntimeException runtimeException = new RuntimeException(str);
                    GeckoUpdateListener geckoUpdateListener = this.a.LIZLLL;
                    if (geckoUpdateListener != null) {
                        geckoUpdateListener.onActivateFail(prepareMeta.getPack(), runtimeException);
                        geckoUpdateListener.onUpdateFailed(prepareMeta.getPack(), runtimeException);
                        geckoUpdateListener.onUpdateFailed(prepareMeta.getChannel(), runtimeException);
                    }
                    Iterator it = ((CopyOnWriteArraySet) C1531890prE.LIZ).iterator();
                    while (it.hasNext()) {
                        GeckoUpdateListener geckoUpdateListener2 = (GeckoUpdateListener) it.next();
                        geckoUpdateListener2.onUpdateFailed(prepareMeta.getPack(), runtimeException);
                        geckoUpdateListener2.onUpdateFailed(prepareMeta.getChannel(), runtimeException);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.iesgurd.upd.Updater$onEventUpdateFailed$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GeckoLogger.LJFF(O.C("onEventUpdateFailed exception: ", th.getMessage()));
                }
                C1559740qa9 c1559740qa9 = this.a.LJFF;
                String channel = prepareMeta.getChannel();
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                c1559740qa9.LIZIZ(channel, str2);
            }
        });
    }
}
