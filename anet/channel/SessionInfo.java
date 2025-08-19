package anet.channel;

/* loaded from: classes3.dex */
public class SessionInfo {
    public final IAuth auth;
    public final DataFrameCb dataFrameCb;
    public final String host;
    public final boolean isAccs;
    public final boolean isKeepAlive;

    public static SessionInfo create(String str, boolean z, boolean z2, IAuth iAuth, DataFrameCb dataFrameCb) {
        return new SessionInfo(str, z, z2, iAuth, dataFrameCb);
    }

    public SessionInfo(String str, boolean z, boolean z2, IAuth iAuth, DataFrameCb dataFrameCb) {
        this.host = str;
        this.isAccs = z2;
        this.auth = iAuth;
        this.isKeepAlive = z;
        this.dataFrameCb = dataFrameCb;
    }
}
