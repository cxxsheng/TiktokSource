package X;

import com.ss.ttvideoengine.configcenter.ConfigItem;
import java.util.Map;

/* renamed from: X.0IKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC468900IKf {
    public static final C0IL6 LIZ = new InterfaceC468900IKf() { // from class: X.0IL6
        @Override // X.InterfaceC468900IKf
        public final Map<Integer, ConfigItem> LIZIZ() {
            return null;
        }

        @Override // X.InterfaceC468900IKf
        public final boolean LIZJ(int i) {
            return false;
        }

        @Override // X.InterfaceC468900IKf
        public final float getFloatOption(int i) {
            return 0.0f;
        }

        @Override // X.InterfaceC468900IKf
        public final int getIntOption(int i) {
            return 0;
        }

        @Override // X.InterfaceC468900IKf
        public final long getLongOption(int i) {
            return 0L;
        }

        @Override // X.InterfaceC468900IKf
        public final String getStringOption(int i) {
            return null;
        }

        @Override // X.InterfaceC468900IKf
        public final void remove(int i) {
        }

        @Override // X.InterfaceC468900IKf
        public final void reset() {
        }

        @Override // X.InterfaceC468900IKf
        public final ConfigItem LIZ(float f, int i) {
            return ConfigItem.LJ;
        }

        @Override // X.InterfaceC468900IKf
        public final ConfigItem setIntOption(int i, int i2) {
            return ConfigItem.LJ;
        }

        @Override // X.InterfaceC468900IKf
        public final ConfigItem setLongOption(int i, long j) {
            return ConfigItem.LJ;
        }

        @Override // X.InterfaceC468900IKf
        public final ConfigItem setStringOption(int i, String str) {
            return ConfigItem.LJ;
        }
    };

    ConfigItem LIZ(float f, int i);

    Map<Integer, ConfigItem> LIZIZ();

    boolean LIZJ(int i);

    float getFloatOption(int i);

    int getIntOption(int i);

    long getLongOption(int i);

    String getStringOption(int i);

    void remove(int i);

    void reset();

    ConfigItem setIntOption(int i, int i2);

    ConfigItem setLongOption(int i, long j);

    ConfigItem setStringOption(int i, String str);
}
