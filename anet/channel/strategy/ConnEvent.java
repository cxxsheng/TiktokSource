package anet.channel.strategy;

/* loaded from: classes3.dex */
public class ConnEvent {
    public boolean isAccs;
    public boolean isSuccess;

    public String toString() {
        if (this.isSuccess) {
            return "ConnEvent#Success";
        }
        return "ConnEvent#Fail";
    }
}
