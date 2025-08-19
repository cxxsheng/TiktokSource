package X;

import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEListener;

/* renamed from: X.0vgP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class HandlerC1755820vgP extends TransmitHandler {
    public final /* synthetic */ VEEditor r;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final void LJI(Message message) {
        String string;
        int i = message.what;
        if (i != 4101) {
            if (i != 4103) {
                if (i != 4105) {
                    if (i != 4117) {
                        if (i != 4133) {
                            if (i == 4157) {
                                this.r.getClass();
                                return;
                            }
                            return;
                        } else {
                            if (this.r.mVideoOutputListener == null) {
                                return;
                            }
                            this.r.mVideoOutputListener.LIZ(message.arg1, message.arg2);
                            return;
                        }
                    }
                    InterfaceC730850Seu interfaceC730850Seu = this.r.mGetImageListener;
                    if (interfaceC730850Seu == null) {
                        return;
                    }
                    interfaceC730850Seu.LIZ(null, -1, -1, -1, 0.0f);
                    this.r.mGetImageListener = null;
                    return;
                }
                if (this.r.mCompileListener == null) {
                    return;
                }
                this.r.mCompileListener.onCompileProgress(((Float) message.obj).floatValue());
                return;
            }
            if (this.r.mCompileListener == null) {
                return;
            }
            if (message.arg1 < 0) {
                VEListener.VEEditorCompileListener vEEditorCompileListener = this.r.mCompileListener;
                int i2 = message.arg1;
                Object obj = message.obj;
                if (obj == null) {
                    string = "";
                } else {
                    string = obj.toString();
                }
                vEEditorCompileListener.onCompileError(i2, i2, 0.0f, string);
            } else {
                this.r.mCompileListener.onCompileDone();
            }
            this.r.mCompileListener = null;
            return;
        }
        if (this.r.mSeekListener == null) {
            return;
        }
        this.r.mSeekListener.LIZ(0);
        this.r.mSeekListener = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1755820vgP(VEEditor vEEditor, Looper looper) {
        super(looper);
        this.r = vEEditor;
    }
}
