package cn.com.infosec.mobile.isec;

/* loaded from: classes35.dex */
public class IsecBase {
    public long ctx;

    private native boolean createContextNative();

    private native void destroyContextNative();

    private native void resetNative();

    public void destroyContext() {
        destroyContextNative();
    }

    public void finalize() {
        destroyContext();
    }

    public long getContext() {
        return this.ctx;
    }

    public void reset() {
        resetNative();
    }

    public IsecBase() {
        createContext();
    }

    public boolean createContext() {
        return createContextNative();
    }

    public boolean isValid() {
        if (this.ctx != 0) {
            return true;
        }
        return false;
    }
}
