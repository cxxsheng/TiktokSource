package X;

/* renamed from: X.0rHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1586760rHj extends AbstractC1586930rI0 {
    public final InterfaceC1586800rHn LJIIJJI;

    public AbstractC1586760rHj(InterfaceC1586800rHn interfaceC1586800rHn) {
        Long lValueOf;
        String messageMethod;
        this.LJIIJJI = interfaceC1586800rHn;
        if (interfaceC1586800rHn != null) {
            lValueOf = Long.valueOf(interfaceC1586800rHn.getMessageId());
        } else {
            lValueOf = null;
        }
        this.LJ = lValueOf;
        if (interfaceC1586800rHn != null) {
            messageMethod = interfaceC1586800rHn.getMessageMethod();
        } else {
            messageMethod = null;
        }
        this.LJFF = messageMethod;
        this.LJI = interfaceC1586800rHn != null ? Long.valueOf(interfaceC1586800rHn.getTimestamp()) : null;
    }
}
