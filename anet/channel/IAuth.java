package anet.channel;

/* loaded from: classes3.dex */
public interface IAuth {

    public interface AuthCallback {
        void onAuthFail(int i, String str);

        void onAuthSuccess();
    }

    void auth(Session session, AuthCallback authCallback);
}
