package cn.ever.cloud.network.retrofit;

/* loaded from: classes41.dex */
public interface NetCall {
    void cancel();

    NetResponse execute();

    NetRequest getRequest();

    boolean setThrottleNetSpeed(long j);
}
