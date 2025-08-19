package X;

import android.net.Uri;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qfA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562850qfA extends ResourceInfo {
    public String LJIILJJIL;
    public String LJIILL;
    public boolean LJIILLIIL;
    public String LJIIZILJ;
    public boolean LJIJ;

    @Override // com.bytedance.lynx.hybrid.resource.model.ResourceInfo
    public final InputStream LIZJ() {
        final InputStream inputStreamLIZJ = super.LIZJ();
        if (inputStreamLIZJ != null) {
            if (inputStreamLIZJ instanceof C1562350qeM) {
                return inputStreamLIZJ;
            }
            return new InputStream(this, inputStreamLIZJ) { // from class: X.0qeM
                public boolean a = true;
                public final List<Byte> b = new ArrayList();
                public boolean c = true;
                public final C1562850qfA d;
                public final InputStream e;

                @Override // java.io.InputStream
                public final int available() throws Exception {
                    try {
                        return this.e.available();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ly.hy.res2.res6", "ava", "java/lang/Exception", ProfileManager.VERSION);
                        LIZ(e);
                        throw e;
                    }
                }

                @Override // java.io.InputStream
                public final boolean markSupported() throws Exception {
                    try {
                        return this.e.markSupported();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ly.hy.res2.res6", "marsup1", "java/lang/Exception", ProfileManager.VERSION);
                        LIZ(e);
                        throw e;
                    }
                }

                @Override // java.io.InputStream
                public final void reset() throws Exception {
                    try {
                        this.e.reset();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ly.hy.res2.res6", "res6", "java/lang/Exception", ProfileManager.VERSION);
                        LIZ(e);
                        throw e;
                    }
                }

                @Override // java.io.InputStream
                public final int read() throws Exception {
                    try {
                        int i = this.e.read();
                        C1562850qfA c1562850qfA = this.d;
                        if (!c1562850qfA.LJIJ) {
                            this.c = false;
                            return i;
                        }
                        if (i != -1 && C1563460qg9.LIZ.LIZ(c1562850qfA.LJIILL) == null) {
                            try {
                                ((ArrayList) this.b).add(Byte.valueOf((byte) i));
                                return i;
                            } catch (OutOfMemoryError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ly.hy.res2.res6", "rea", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                                ((ArrayList) this.b).clear();
                                this.c = false;
                            }
                        }
                        return i;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ly.hy.res2.res6", "rea", "java/lang/Exception", ProfileManager.VERSION);
                        LIZ(e2);
                        throw e2;
                    }
                }

                @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public final void close() throws Exception {
                    try {
                        this.e.close();
                        if (this.a) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("res_src", this.d.getSrcUri());
                            String strLIZ = C1351700lAb.LIZ(this.d.getSrcUri(), "channel");
                            if (strLIZ != null) {
                                jSONObject.put("res_channel", strLIZ);
                            }
                            jSONObject.put("res_state", "success");
                            jSONObject.put("res_from", this.d.LIZ());
                            String containerID = this.d.getContainerID();
                            CustomInfo.Builder builder = new CustomInfo.Builder("hybrid_monitor_resource_consume");
                            String str = this.d.LIZJ;
                            if (str == null) {
                                str = "hybridkit_default_bid";
                            }
                            builder.setBid(str);
                            builder.setCategory(jSONObject);
                            CustomInfo customInfoBuild = builder.build();
                            Intrinsics.checkExpressionValueIsNotNull(customInfoBuild, "CustomInfo.Builder(\"hybr…ategory(category).build()");
                            C1562740qez.LIZIZ(containerID, customInfoBuild);
                            if (Intrinsics.areEqual(this.d.LJIIZILJ, "template") && this.c) {
                                final C1562370qeO c1562370qeO = C1563460qg9.LIZ;
                                final String str2 = this.d.LJIILL;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                List<Byte> list = this.b;
                                c1562370qeO.getClass();
                                if (str2.length() != 0) {
                                    final ArrayList arrayList = (ArrayList) list;
                                    if (!arrayList.isEmpty()) {
                                        Task.call(new Callable<Unit>() { // from class: X.0qeN
                                            @Override // java.util.concurrent.Callable
                                            public final Unit call() {
                                                C1562380qeP c1562380qeP;
                                                try {
                                                    if ((!arrayList.isEmpty()) && (c1562380qeP = c1562370qeO.LIZ) != null) {
                                                    }
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.ly.hy.res2.mem.MemoryManager$updateByteArrayCache$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }, Task.BACKGROUND_EXECUTOR);
                                    }
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ly.hy.res2.res6", "clo", "java/lang/Exception", ProfileManager.VERSION);
                        LIZ(e);
                        throw e;
                    }
                }

                @Override // java.io.InputStream
                public final void mark(int i) throws Exception {
                    try {
                        this.e.mark(i);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ly.hy.res2.res6", "mar", "java/lang/Exception", ProfileManager.VERSION);
                        LIZ(e);
                        throw e;
                    }
                }

                @Override // java.io.InputStream
                public final long skip(long j) throws Exception {
                    try {
                        return this.e.skip(j);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ly.hy.res2.res6", "sk", "java/lang/Exception", ProfileManager.VERSION);
                        LIZ(e);
                        throw e;
                    }
                }

                public final void LIZ(Exception exc) throws JSONException {
                    this.a = false;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("res_src", this.d.getSrcUri());
                    String strLIZ = C1351700lAb.LIZ(this.d.getSrcUri(), "channel");
                    if (strLIZ != null) {
                        jSONObject.put("res_channel", strLIZ);
                    }
                    jSONObject.put("res_state", "failed");
                    jSONObject.put("res_from", this.d.LIZ());
                    jSONObject.put("res_message", exc.getMessage());
                    String containerID = this.d.getContainerID();
                    CustomInfo.Builder builder = new CustomInfo.Builder("hybrid_monitor_resource_consume");
                    String str = this.d.LIZJ;
                    if (str == null) {
                        str = "hybridkit_default_bid";
                    }
                    builder.setBid(str);
                    builder.setCategory(jSONObject);
                    CustomInfo customInfoBuild = builder.build();
                    Intrinsics.checkExpressionValueIsNotNull(customInfoBuild, "CustomInfo.Builder(\"hybr…ategory(category).build()");
                    C1562740qez.LIZIZ(containerID, customInfoBuild);
                }

                @Override // java.io.InputStream
                public final int read(byte[] bArr) throws Exception {
                    try {
                        int i = this.e.read(bArr);
                        C1562850qfA c1562850qfA = this.d;
                        if (!c1562850qfA.LJIJ) {
                            this.c = false;
                            return i;
                        }
                        if (bArr != null && bArr.length != 0 && i > 0 && C1563460qg9.LIZ.LIZ(c1562850qfA.LJIILL) == null) {
                            try {
                                if (i == bArr.length) {
                                    ((ArrayList) this.b).addAll(ArraysKt___ArraysKt.toList(bArr));
                                    return i;
                                }
                                ((ArrayList) this.b).addAll(ArraysKt___ArraysKt.toList(bArr).subList(0, i));
                                return i;
                            } catch (OutOfMemoryError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ly.hy.res2.res6", "rea", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                                ((ArrayList) this.b).clear();
                                this.c = false;
                            }
                        }
                        return i;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ly.hy.res2.res6", "rea", "java/lang/Exception", ProfileManager.VERSION);
                        LIZ(e2);
                        throw e2;
                    }
                }

                {
                    this.d = this;
                    this.e = inputStreamLIZJ;
                }

                @Override // java.io.InputStream
                public final int read(byte[] bArr, int i, int i2) throws Exception {
                    try {
                        int i3 = this.e.read(bArr, i, i2);
                        C1562850qfA c1562850qfA = this.d;
                        if (!c1562850qfA.LJIJ) {
                            this.c = false;
                            return i3;
                        }
                        if (bArr != null && bArr.length != 0 && i3 > 0 && C1563460qg9.LIZ.LIZ(c1562850qfA.LJIILL) == null) {
                            try {
                                if (i3 == bArr.length) {
                                    ((ArrayList) this.b).addAll(ArraysKt___ArraysKt.toList(bArr));
                                    return i3;
                                }
                                ((ArrayList) this.b).addAll(ArraysKt___ArraysKt.toList(bArr).subList(0, i3));
                                return i3;
                            } catch (OutOfMemoryError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ly.hy.res2.res6", "rea", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                                ((ArrayList) this.b).clear();
                                this.c = false;
                            }
                        }
                        return i3;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ly.hy.res2.res6", "rea", "java/lang/Exception", ProfileManager.VERSION);
                        LIZ(e2);
                        throw e2;
                    }
                }
            };
        }
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1562850qfA(Uri uri, long j, int i) {
        boolean z;
        String str;
        long j2 = j;
        if ((i & 64) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 512) != 0) {
            str = "";
        } else {
            str = null;
        }
        super(uri, null, null, null, false, 0L, z, null, null, str, (i & 1024) != 0 ? 0L : j2);
        this.LJIIZILJ = "";
    }
}
