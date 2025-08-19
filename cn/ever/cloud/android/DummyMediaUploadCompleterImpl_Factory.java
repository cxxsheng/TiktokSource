package cn.ever.cloud.android;

import X.InterfaceC343630DSk;

/* loaded from: classes6.dex */
public final class DummyMediaUploadCompleterImpl_Factory implements InterfaceC343630DSk<DummyMediaUploadCompleterImpl> {
    public static final DummyMediaUploadCompleterImpl_Factory INSTANCE = new DummyMediaUploadCompleterImpl_Factory();

    public static DummyMediaUploadCompleterImpl_Factory create() {
        return INSTANCE;
    }

    public static DummyMediaUploadCompleterImpl newDummyMediaUploadCompleterImpl() {
        return new DummyMediaUploadCompleterImpl();
    }

    public static DummyMediaUploadCompleterImpl provideInstance() {
        return new DummyMediaUploadCompleterImpl();
    }

    @Override // X.InterfaceC343270DRa
    public DummyMediaUploadCompleterImpl get() {
        return provideInstance();
    }
}
