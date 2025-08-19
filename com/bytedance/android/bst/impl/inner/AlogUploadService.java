package com.bytedance.android.bst.impl.inner;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes44.dex */
public final class AlogUploadService {
    public boolean LIZ;
    public final List<AppLogEvent> LIZIZ = new ArrayList();
    public final List<String> LIZJ = new ArrayList();
    public boolean LIZLLL;

    public static final class AppLogEvent {
        public final String btm;
        public final boolean isBst;

        private Object[] getObjects() {
            return new Object[]{this.btm, Boolean.valueOf(this.isBst)};
        }

        public final AppLogEvent copy(String str, boolean z) {
            return new AppLogEvent(str, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AppLogEvent) {
                return CheckNpe.checkEqual(((AppLogEvent) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("AlogUploadService$AppLogEvent:%s,%s", getObjects());
        }

        public final String getBtm() {
            return this.btm;
        }

        public final boolean isBst() {
            return this.isBst;
        }

        public AppLogEvent(String str, boolean z) {
            this.btm = str;
            this.isBst = z;
        }
    }
}
