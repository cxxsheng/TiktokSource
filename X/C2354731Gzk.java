package X;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.alphaplayer.model.Align;
import com.ss.android.ugc.aweme.live.alphaplayer.model.Axis;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskCustomDrawCallback;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;
import com.ss.android.ugc.aweme.live.alphaplayer.model.Radio;
import com.ss.android.ugc.aweme.live.alphaplayer.model.Rect;
import com.ss.android.ugc.aweme.live.alphaplayer.render.LayerRenderException;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Gzk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354731Gzk implements C1H00, Handler.Callback {
    public C2354741Gzl A;
    public Map<String, Map<String, DataSource.Element>> B;
    public InterfaceC21398518hw E;
    public boolean F;
    public TransmitHandler G;
    public PthreadHandlerThreadV2 H;
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public C1FRY f4947J;
    public final C2339031GaQ K;
    public final Handler L;
    public final InterfaceC2354641Gzb M;
    public DelegateOnFrameAvailableListener _d_p;
    public FloatBuffer d;
    public FloatBuffer e;
    public FloatBuffer f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public SurfaceTexture l;
    public InterfaceC2354781Gzp p;
    public final InterfaceC2354591GzW q;
    public DataSource.Area s;

    /* renamed from: t, reason: collision with root package name */
    public DataSource.Area f4949t;
    public DataSource.Area u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;
    public final float[] a = new float[8];
    public final float[] b = new float[8];
    public final float[] c = new float[8];

    /* renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f4948m = new AtomicBoolean(false);
    public final AtomicBoolean n = new AtomicBoolean(false);
    public final AtomicInteger o = new AtomicInteger(0);
    public DataSource.ScaleType r = DataSource.ScaleType.ScaleAspectFill;
    public List<DataSource.Layer> C = null;
    public final Radio D = new Radio();

    public final void LIZLLL() {
        if (this.I && this.H == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("renderWorker");
            this.H = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(this.H.getLooper(), this);
            QmiHandler.setName2(transmitHandler, "VideoRenderer_initRenderWorkerIfNeed_renderHandler");
            this.G = transmitHandler;
        }
    }

    public final void LJFF() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2;
        TransmitHandler transmitHandler;
        if (this.I && (transmitHandler = this.G) != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        if (this.I && (pthreadHandlerThreadV2 = this.H) != null) {
            pthreadHandlerThreadV2.quit();
            this.H = null;
        }
        C1FRY c1fry = this.f4947J;
        if (c1fry != null) {
            ((LinkedHashMap) c1fry.LIZ).clear();
            this.f4947J = null;
        }
    }

    public final void LJI() {
        C2354741Gzl c2354741Gzl = this.A;
        if (c2354741Gzl != null) {
            Iterator it = ((HashMap) c2354741Gzl.LJIILL).entrySet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
                if (iIntValue != 0) {
                    GLES20.glDeleteTextures(1, new int[]{iIntValue}, 0);
                }
            }
            Iterator it2 = ((HashMap) c2354741Gzl.LJIILJJIL).entrySet().iterator();
            while (it2.hasNext()) {
                MaskSrc maskSrc = (MaskSrc) ((Map.Entry) it2.next()).getValue();
                MaskCustomDrawCallback maskDrawCallback = maskSrc.getMaskDrawCallback();
                if (maskDrawCallback != null) {
                    maskDrawCallback.release();
                }
                maskSrc.getBitmap();
            }
            ((HashMap) c2354741Gzl.LJIILJJIL).clear();
            ((HashMap) c2354741Gzl.LJIILL).clear();
            ((ArrayList) c2354741Gzl.LJIILLIIL).clear();
            this.A = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            if (message.what == 1 && this.q != null) {
                this.f4948m.compareAndSet(false, true);
                this.q.requestRender();
            }
            return false;
        } finally {
            StackCarrier.restore();
        }
    }

    public final void LIZ(List<MaskSrc> list) {
        if (this.B != null && list != null && !list.isEmpty()) {
            C2354741Gzl c2354741Gzl = new C2354741Gzl(this.q.getContext(), list);
            this.A = c2354741Gzl;
            c2354741Gzl.LJIJ = new C2354751Gzm(this.h, this.i, this.j, this.k);
            if (this.q.LIZ()) {
                this.A.LIZIZ();
            }
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2;
        TransmitHandler transmitHandler;
        if (this.I && (pthreadHandlerThreadV2 = this.H) != null && ThreadMethodProxy.isAlive(pthreadHandlerThreadV2) && (transmitHandler = this.G) != null) {
            transmitHandler.sendEmptyMessage(1);
        } else if (this.q != null) {
            this.f4948m.compareAndSet(false, true);
            this.q.requestRender();
        }
        InterfaceC2354641Gzb interfaceC2354641Gzb = this.M;
        if (interfaceC2354641Gzb != null) {
            interfaceC2354641Gzb.onFrameAvailable();
        }
    }

    public final List<String> LIZJ(C405050Fng c405050Fng) {
        C2354741Gzl c2354741Gzl = this.A;
        List<DataSource.Layer> list = this.C;
        if (c2354741Gzl == null || list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            DataSource.Layer layer = (DataSource.Layer) it.next();
            int i = layer.type;
            if (i == 1 || i == 0) {
                if (layer.enableTap) {
                    if (((DataSource.Area) ((HashMap) c2354741Gzl.LJIIZILJ).get(layer.name)) != null) {
                        double d = c405050Fng.LIZ;
                        if (d >= r7.left && d <= r7.right) {
                            double d2 = c405050Fng.LIZIZ;
                            if (d2 <= r7.top && d2 >= r7.bottom) {
                                arrayList2.add(layer.name);
                            }
                        }
                    }
                }
            }
        }
        return arrayList2;
    }

    public final void LJII(DataSource.DataInfo dataInfo) {
        this.r = dataInfo.getScaleType();
        this.v = dataInfo.getVideoWidth();
        this.w = dataInfo.getVideoHeight();
        this.x = dataInfo.getActualWidth();
        this.y = dataInfo.getActualHeight();
        if (dataInfo.isSupportZip()) {
            DataSource.Area rgbArea = dataInfo.getRgbArea();
            rgbArea.normalize(dataInfo.getVideoWidth(), dataInfo.getVideoHeight());
            this.f4949t = rgbArea;
            DataSource.Area alphaArea = dataInfo.getAlphaArea();
            alphaArea.normalize(dataInfo.getVideoWidth(), dataInfo.getVideoHeight());
            this.s = alphaArea;
        } else {
            this.f4949t = new DataSource.Area(0.5f, 0.0f, 1.0f, 1.0f);
            this.s = new DataSource.Area(0.0f, 0.0f, 0.5f, 1.0f);
        }
        this.u = new DataSource.Area(0.0f, 0.0f, 1.0f, 1.0f);
        if (dataInfo.isSupportMask()) {
            this.B = dataInfo.getMasks();
        } else {
            this.B = null;
        }
        this.z = dataInfo.getTotalFrame();
        if (dataInfo.isSupportLayers()) {
            this.C = dataInfo.getLayers();
            C1FRY c1fry = this.f4947J;
            if (c1fry != null) {
                ((LinkedHashMap) c1fry.LIZ).clear();
                this.f4947J = null;
            }
            List<DataSource.Layer> list = this.C;
            if (list != null) {
                this.f4947J = new C1FRY(list, new C2354751Gzm(this.h, this.i, this.j, this.k));
            }
        } else {
            this.C = null;
        }
        C2354771Gzo.LIZIZ(this.u);
        float[] fArr = this.a;
        DataSource.Area area = this.u;
        C2354771Gzo.LIZJ(fArr, area.left, area.top, area.right, area.bottom);
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(this.a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(this.a);
        this.d = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.position(0);
        float[] fArr2 = this.b;
        DataSource.Area area2 = this.f4949t;
        C2354771Gzo.LIZJ(fArr2, area2.left, area2.top, area2.right, area2.bottom);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(this.b.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer2.put(this.b);
        this.e = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.position(0);
        float[] fArr3 = this.c;
        DataSource.Area area3 = this.s;
        C2354771Gzo.LIZJ(fArr3, area3.left, area3.top, area3.right, area3.bottom);
        FloatBuffer floatBufferAsFloatBuffer3 = ByteBuffer.allocateDirect(this.c.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer3.put(this.c);
        this.f = floatBufferAsFloatBuffer3;
        floatBufferAsFloatBuffer3.position(0);
        this.D.clear();
        LJI();
        this.M.LIZ(this.r);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) throws LayerRenderException {
        Map<String, DataSource.Element> map;
        DataSource.Element element;
        DataSource.Area area;
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i = 1;
        if (this.f4948m.compareAndSet(true, false)) {
            try {
                this.l.updateTexImage();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.ren.VideoRenderer", "odrafra", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (!this.n.get()) {
            if (!this.q.getLastFrameHold()) {
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(16640);
            }
            GLES20.glFinish();
            return;
        }
        this.o.addAndGet(1);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
        int iLIZ = this.p.LIZ();
        int i2 = this.o.get();
        if (iLIZ > i2 + 2) {
            this.o.set(iLIZ);
        } else {
            iLIZ = i2;
        }
        if (this.d != null && this.e != null && this.f != null) {
            GLES20.glUseProgram(this.h);
            GLES20.glGetError();
            this.d.position(0);
            GLES20.glVertexAttribPointer(this.i, 2, 5126, false, 0, (Buffer) this.d);
            GLES20.glGetError();
            GLES20.glEnableVertexAttribArray(this.i);
            GLES20.glGetError();
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, this.g);
            this.e.position(0);
            GLES20.glVertexAttribPointer(this.j, 2, 5126, false, 0, (Buffer) this.e);
            GLES20.glGetError();
            GLES20.glEnableVertexAttribArray(this.j);
            GLES20.glGetError();
            this.f.position(0);
            GLES20.glVertexAttribPointer(this.k, 2, 5126, false, 0, (Buffer) this.f);
            GLES20.glGetError();
            GLES20.glEnableVertexAttribArray(this.k);
            GLES20.glGetError();
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glGetError();
        }
        Map<String, Map<String, DataSource.Element>> map2 = this.B;
        Throwable th = null;
        if (map2 != null) {
            map = map2.get(String.valueOf(iLIZ % this.z));
        } else {
            map = null;
        }
        List<DataSource.Layer> list = this.C;
        if (list != null) {
            for (DataSource.Layer layer : list) {
                int i3 = layer.type;
                if (i3 != 0 && i3 != i) {
                    if (i3 == 2) {
                        String str = layer.name;
                        C1FRY c1fry = this.f4947J;
                        if (c1fry != null && !c1fry.LIZIZ.contains(str)) {
                            DataSource.Layer layer2 = (DataSource.Layer) ((LinkedHashMap) c1fry.LIZ).get(str);
                            if (layer2 != null) {
                                if (layer2.alphaArea != null && (area = layer2.rgbArea) != null) {
                                    if (layer2.type == 2) {
                                        C2354751Gzm c2354751Gzm = c1fry.LJFF;
                                        Rect rect = c1fry.LIZJ;
                                        Rect.Companion companion = Rect.Companion;
                                        Rect rectNormalized = companion.from(area, false).normalized(c1fry.LIZLLL, c1fry.LJ);
                                        DataSource.Area area2 = layer2.alphaArea;
                                        Intrinsics.checkExpressionValueIsNotNull(area2, "layer.alphaArea");
                                        c2354751Gzm.LIZ(rect, rectNormalized, companion.from(area2, false).normalized(c1fry.LIZLLL, c1fry.LJ));
                                    } else {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("layer ");
                                        sb.append(layer2.name);
                                        sb.append(" is not a video layer");
                                        throw new LayerRenderException(StringBuilderCache.release(sb), th);
                                    }
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("rgb area or alpha area is null: rgbArea=");
                                    sb2.append(layer2.rgbArea);
                                    sb2.append(", alphaArea=");
                                    sb2.append(layer2.alphaArea);
                                    throw new LayerRenderException(StringBuilderCache.release(sb2), th);
                                }
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("no such layer: layerName=");
                                sb3.append(str);
                                throw new LayerRenderException(StringBuilderCache.release(sb3), th);
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    String str2 = layer.name;
                    int i4 = this.z;
                    C2354741Gzl c2354741Gzl = this.A;
                    if (map != null && c2354741Gzl != null && (element = map.get(str2)) != null) {
                        th = null;
                        c2354741Gzl.LIZ(this.g, iLIZ, i4, this.v, this.w, this.x, this.y, this.D, str2, element, layer);
                    }
                }
                i = 1;
            }
        } else {
            int i5 = this.z;
            if (map != null) {
                for (Map.Entry<String, DataSource.Element> entry : map.entrySet()) {
                    C2354741Gzl c2354741Gzl2 = this.A;
                    if (c2354741Gzl2 != null) {
                        c2354741Gzl2.LIZ(this.g, iLIZ, i5, this.v, this.w, this.x, this.y, this.D, entry.getKey(), entry.getValue(), null);
                    }
                }
            }
        }
        GLES20.glFinish();
        InterfaceC21398518hw interfaceC21398518hw = this.E;
        if (interfaceC21398518hw != null && this.F) {
            interfaceC21398518hw.LIZJ();
            this.F = false;
        }
        InterfaceC2354641Gzb interfaceC2354641Gzb = this.M;
        if (interfaceC2354641Gzb != null) {
            interfaceC2354641Gzb.LIZLLL(jUptimeMillis);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        C2339031GaQ c2339031GaQ;
        int iLIZIZ = C1784480wQd.LIZIZ(C1784480wQd.LIZJ(this.q.getResources(), "video/video_vertex.sh"), C1784480wQd.LIZJ(this.q.getResources(), "video/video_frag.sh"));
        this.h = iLIZIZ;
        if (iLIZIZ != 0) {
            this.i = GLES20.glGetAttribLocation(iLIZIZ, "aPosition");
            GLES20.glGetError();
            if (this.i != -1) {
                this.j = GLES20.glGetAttribLocation(this.h, "aTextureCoord");
                GLES20.glGetError();
                if (this.j != -1) {
                    this.k = GLES20.glGetAttribLocation(this.h, "aAlphaTextureCoord");
                    GLES20.glGetError();
                    int i = this.k;
                    if (i != -1) {
                        C1FRY c1fry = this.f4947J;
                        if (c1fry != null) {
                            c1fry.LJFF = new C2354751Gzm(this.h, this.i, this.j, i);
                        }
                        C2354741Gzl c2354741Gzl = this.A;
                        if (c2354741Gzl != null) {
                            c2354741Gzl.LJIJ = new C2354751Gzm(this.h, this.i, this.j, this.k);
                        }
                    } else {
                        throw new RuntimeException("Could not get attrib location for aAlphaTextureCoord");
                    }
                } else {
                    throw new RuntimeException("Could not get attrib location for aTextureCoord");
                }
            } else {
                throw new RuntimeException("Could not get attrib location for aPosition");
            }
        }
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i2 = iArr[0];
        this.g = i2;
        GLES20.glBindTexture(36197, i2);
        GLES20.glGetError();
        GLES20.glTexParameterf(36197, 10241, 9728.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.g);
        this.l = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(this.q.getMeasuredWidth(), this.q.getMeasuredHeight());
        Handler handler = this.L;
        if (handler != null && (c2339031GaQ = this.K) != null && c2339031GaQ.LJI) {
            TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this.l, this, handler);
        } else {
            TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this.l, this);
        }
        Surface surface = new Surface(this.l);
        InterfaceC2354781Gzp interfaceC2354781Gzp = this.p;
        if (interfaceC2354781Gzp != null) {
            interfaceC2354781Gzp.LIZIZ(surface);
        }
        this.f4948m.compareAndSet(true, false);
        C2354741Gzl c2354741Gzl2 = this.A;
        if (c2354741Gzl2 != null) {
            c2354741Gzl2.LIZIZ();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
        InterfaceC2354641Gzb interfaceC2354641Gzb = this.M;
        if (interfaceC2354641Gzb != null) {
            interfaceC2354641Gzb.LJFF(i, i2);
        }
    }

    public final void LJIIIIZZ(float f, float f2, float f3, float f4) {
        if (this.d == null) {
            return;
        }
        this.D.set(f, f2, f3, f4);
        float[] fArr = this.a;
        DataSource.Area area = this.u;
        C2354771Gzo.LIZJ(fArr, area.left + (f * 2.0f), area.top - (f2 * 2.0f), area.right - (f3 * 2.0f), area.bottom + (f4 * 2.0f));
        this.d.position(0);
        this.d.put(this.a);
    }

    public C2354731Gzk(InterfaceC2354591GzW interfaceC2354591GzW, C2339031GaQ c2339031GaQ, Handler handler, InterfaceC2354641Gzb interfaceC2354641Gzb) {
        this.q = interfaceC2354591GzW;
        this.K = c2339031GaQ;
        this.L = handler;
        this.I = c2339031GaQ.LJIIJ;
        this.M = interfaceC2354641Gzb;
        LIZLLL();
    }

    public final void LIZIZ(float f, float f2, float f3, float f4) {
        if (this.e != null && this.f4949t != null && this.f != null && this.s != null) {
            float f5 = (1.0f - f3) - f;
            float f6 = (1.0f - f2) - f4;
            this.D.set((-f) / f5, (-f2) / f6, (-f3) / f5, (-f4) / f6);
            float[] fArr = this.b;
            DataSource.Area area = this.f4949t;
            float fWidth = area.left + (area.width() * f);
            DataSource.Area area2 = this.f4949t;
            float fHeight = area2.top + (area2.height() * f2);
            DataSource.Area area3 = this.f4949t;
            float fWidth2 = area3.right - (area3.width() * f3);
            DataSource.Area area4 = this.f4949t;
            C2354771Gzo.LIZJ(fArr, fWidth, fHeight, fWidth2, area4.bottom - (area4.height() * f4));
            this.e.position(0);
            this.e.put(this.b);
            float[] fArr2 = this.c;
            DataSource.Area area5 = this.s;
            float fWidth3 = area5.left + (f * area5.width());
            DataSource.Area area6 = this.s;
            float fHeight2 = area6.top + (f2 * area6.height());
            DataSource.Area area7 = this.s;
            float fWidth4 = area7.right - (f3 * area7.width());
            DataSource.Area area8 = this.s;
            C2354771Gzo.LIZJ(fArr2, fWidth3, fHeight2, fWidth4, area8.bottom - (f4 * area8.height()));
            this.f.position(0);
            this.f.put(this.c);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void LJ(float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        float f8 = 0.0f;
        if (f > 0.0f && f2 > 0.0f && f3 > 0.0f && f4 > 0.0f) {
            C1FRY c1fry = this.f4947J;
            if (c1fry != null) {
                DataSource.ScaleType scaleType = this.r;
                float f9 = this.v;
                float f10 = this.w;
                float f11 = this.x;
                float f12 = this.y;
                c1fry.LIZLLL = f9;
                c1fry.LJ = f10;
                Rect.Companion companion = Rect.Companion;
                Rect rectWh = companion.wh(f11, f12);
                Rect rectWh2 = companion.wh(f, f2);
                switch (C2354721Gzj.LIZ[scaleType.ordinal()]) {
                    case 1:
                        c1fry.LIZJ = rectWh2.normalized(f, f2).toGL();
                        break;
                    case 2:
                        rectWh2 = rectWh.fitted(rectWh2, Axis.Longer).aligned(rectWh2, Axis.Shorter, Align.Center);
                        c1fry.LIZJ = rectWh2.normalized(f, f2).toGL();
                        break;
                    case 3:
                        rectWh2 = rectWh.fitted(rectWh2, Axis.Shorter).aligned(rectWh2, Axis.Longer, Align.Center);
                        c1fry.LIZJ = rectWh2.normalized(f, f2).toGL();
                        break;
                    case 4:
                        rectWh2 = rectWh.fitted(rectWh2, Axis.Shorter).aligned(rectWh2, Axis.Longer, Align.Center).aligned(rectWh2, Axis.Y, Align.Start);
                        c1fry.LIZJ = rectWh2.normalized(f, f2).toGL();
                        break;
                    case 5:
                        rectWh2 = rectWh.fitted(rectWh2, Axis.Shorter).aligned(rectWh2, Axis.Longer, Align.Center).aligned(rectWh2, Axis.Y, Align.End);
                        c1fry.LIZJ = rectWh2.normalized(f, f2).toGL();
                        break;
                    case 6:
                        rectWh2 = rectWh.fitted(rectWh2, Axis.Shorter).aligned(rectWh2, Axis.Longer, Align.Center).aligned(rectWh2, Axis.X, Align.Start);
                        c1fry.LIZJ = rectWh2.normalized(f, f2).toGL();
                        break;
                    case 7:
                        rectWh2 = rectWh.fitted(rectWh2, Axis.Shorter).aligned(rectWh2, Axis.Longer, Align.Center).aligned(rectWh2, Axis.X, Align.End);
                        c1fry.LIZJ = rectWh2.normalized(f, f2).toGL();
                        break;
                    case 8:
                        rectWh2 = rectWh.fitted(rectWh2, Axis.X).aligned(rectWh2, Axis.Y, Align.Start);
                        c1fry.LIZJ = rectWh2.normalized(f, f2).toGL();
                        break;
                    case 9:
                        rectWh2 = rectWh.fitted(rectWh2, Axis.X).aligned(rectWh2, Axis.Y, Align.End);
                        c1fry.LIZJ = rectWh2.normalized(f, f2).toGL();
                        break;
                    case 10:
                        rectWh2 = rectWh.fitted(rectWh2, Axis.Y).aligned(rectWh2, Axis.X, Align.Start);
                        c1fry.LIZJ = rectWh2.normalized(f, f2).toGL();
                        break;
                    case 11:
                        rectWh2 = rectWh.fitted(rectWh2, Axis.Y).aligned(rectWh2, Axis.X, Align.End);
                        c1fry.LIZJ = rectWh2.normalized(f, f2).toGL();
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            float f13 = f / f2;
            float f14 = f3 / f4;
            if (f13 > f14) {
                f6 = (1.0f - (f2 / (f / f14))) / 2.0f;
                f5 = 0.0f;
            } else {
                f5 = (1.0f - (f / (f2 * f14))) / 2.0f;
                f6 = 0.0f;
            }
            switch (C2354701Gzh.LIZ[this.r.ordinal()]) {
                case 1:
                    LIZIZ(0.0f, 0.0f, 0.0f, 0.0f);
                    return;
                case 2:
                    if (f13 > f14) {
                        f7 = 0.0f;
                        f8 = (1.0f - ((f2 * f14) / f)) / 2.0f;
                    } else {
                        f7 = (1.0f - ((f / f14) / f2)) / 2.0f;
                    }
                    LJIIIIZZ(f8, f7, f8, f7);
                    return;
                case 3:
                    LIZIZ(f5, f6, f5, f6);
                    return;
                case 4:
                    LIZIZ(f5, 0.0f, f5, f6 * 2.0f);
                    return;
                case 5:
                    LIZIZ(f5, f6 * 2.0f, f5, 0.0f);
                    return;
                case 6:
                    LIZIZ(0.0f, f6, f5 * 2.0f, f6);
                    return;
                case 7:
                    LIZIZ(f5 * 2.0f, f6, 0.0f, f6);
                    return;
                case 8:
                    LJIIIIZZ(0.0f, 0.0f, 0.0f, ((1.0f - ((f / f14) / f2)) / 2.0f) * 2.0f);
                    return;
                case 9:
                    LJIIIIZZ(0.0f, ((1.0f - ((f / f14) / f2)) / 2.0f) * 2.0f, 0.0f, 0.0f);
                    return;
                case 10:
                    LJIIIIZZ(0.0f, 0.0f, ((1.0f - ((f2 * f14) / f)) / 2.0f) * 2.0f, 0.0f);
                    return;
                case 11:
                    LJIIIIZZ(((1.0f - ((f2 * f14) / f)) / 2.0f) * 2.0f, 0.0f, 0.0f, 0.0f);
                    return;
                default:
                    return;
            }
        }
    }
}
