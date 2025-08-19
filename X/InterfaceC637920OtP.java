package X;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.livelinksdk.Client;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.livestreamv2.recorder.IRecorderManager;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.utils.TEBundle;
import com.ss.optimizer.live.sdk.dns.DnsOptimizer;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0OtP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC637920OtP {
    void A(String str);

    boolean B();

    void C(View view);

    void D(int i, int i2, int i3, long j);

    void E(ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener);

    int F(Object obj);

    void G(Bundle bundle, ILiveStream.CatchPicCallback catchPicCallback);

    void H(InterfaceC631080OiN interfaceC631080OiN);

    void I(int i);

    void J(ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener);

    void K(String str);

    LiveCore.Builder L();

    Map<String, Double> LIZ();

    void LJIILJJIL();

    void LJJJJL(String str);

    void LJJJJLI(String str);

    Client LJLJJL(C641020OyP c641020OyP);

    ILayerControl LJLJJLL();

    void LJLJL();

    void LJZL(boolean z, String str);

    void LL(JSONObject jSONObject);

    RenderVideoSink LLD(String str);

    void LLF(int i);

    void LLFF(int i, int i2);

    void M();

    void N(float f);

    void O();

    void P(boolean z);

    boolean Q();

    void R(String str);

    void S(C631740OjR c631740OjR);

    void T(ILiveStream.ILiveStreamErrorListener iLiveStreamErrorListener);

    void U(C630730Oho c630730Oho);

    void V();

    void W(Boolean bool, String str);

    void X(View view);

    void Y(ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener);

    void Z(C1450450njs c1450450njs, String str);

    void a0(int i, String str);

    int addSeiField(String str, Object obj, int i, boolean z, boolean z2);

    boolean audioMute();

    void b0(DnsOptimizer dnsOptimizer);

    void c();

    void c0(ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener);

    IInputVideoStream createInputVideoStream();

    boolean d();

    int d0();

    void e(boolean z);

    void e0();

    void f();

    boolean f0();

    void g0(C631020OiH c631020OiH);

    IAudioFilterManager getAudioFilterMgr();

    LiveCore getLiveCore();

    IRecorderManager getRecorderMgr();

    C15873063g getStatus();

    View getSurfaceView();

    void h0(String str, JSONObject jSONObject);

    void i0();

    void j(boolean z);

    void j0();

    boolean k();

    void k0(Bitmap bitmap);

    void l(String str, C633890Omu c633890Omu);

    String l0();

    void m(int i, int i2, int i3);

    void m0(int i, int i2);

    void n(Bitmap bitmap);

    void n0(int i);

    void o(C1454510nqQ c1454510nqQ);

    void o0(Bundle bundle, ILiveStream.CatchMediaDataCallback catchMediaDataCallback);

    void p(C630730Oho c630730Oho);

    C15863062w p0();

    void pause(String str);

    void pauseEffect();

    void q(int i);

    void q0();

    void r();

    void release();

    void resume(String str);

    void resumeEffect();

    void s();

    void setErrorListener(ILiveStream.ILiveStreamErrorListener iLiveStreamErrorListener);

    void setInfoListener(ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener);

    void setPublishPlanarRender(boolean z);

    void start(String str);

    void start(List<String> list);

    void startVideoCapture();

    void startZoom(float f);

    void stop();

    void stopVideoCapture();

    void switchVideoCapture(int i);

    float t();

    void u(ILiveStream.ILiveStreamErrorListener iLiveStreamErrorListener);

    void unregisterScreenAudioPlayBack();

    void updateSdkParams(TEBundle tEBundle);

    void updateSdkParams(String str);

    long v(AudioDeviceModule.AudioRenderSink audioRenderSink, int i, int i2, boolean z);

    void w();

    void x(String str, boolean z);

    int y();

    void z(float f);
}
