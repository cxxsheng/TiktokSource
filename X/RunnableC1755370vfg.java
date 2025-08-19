package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ttve.nativePort.TEVideoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VECommonCallback;
import java.io.File;
import java.util.Locale;

/* renamed from: X.0vfg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class RunnableC1755370vfg implements Runnable {
    public CallbackRunnable _d_p;
    public String a;
    public String b;
    public String c;
    public VECommonCallback d;
    public boolean e;
    public String f;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f3734m;
    public int g = 50;
    public int h = 50;
    public int i = 100;
    public int j = 100;
    public int n = -1;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        if (!TextUtils.isEmpty(this.b) && !TextUtils.isEmpty(this.c) && !this.e) {
            this.e = true;
            if (this.k) {
                str = String.format(Locale.US, "ffmpeg -f rawvideo -s %dx%d -pix_fmt rgba -y -i %s -vf palettegen=reserve_transparent=on %s", Integer.valueOf(this.l), Integer.valueOf(this.f3734m), this.b, this.a);
            } else {
                str = String.format("ffmpeg -y -i %s -vf palettegen %s", this.b, this.a);
            }
            int iExecuteFFmpegCommand = TEVideoUtils.executeFFmpegCommand(str, null);
            if (iExecuteFFmpegCommand != 0) {
                this.e = false;
                VECommonCallback vECommonCallback = this.d;
                if (vECommonCallback != null) {
                    vECommonCallback.onCallback(MessageConstant.MessageType.MESSAGE_DATA, iExecuteFFmpegCommand, 0.0f, "ffmpeg gen palette");
                    return;
                }
                return;
            }
            if (this.k) {
                str2 = String.format(Locale.US, "ffmpeg -f rawvideo -s %dx%d -pix_fmt rgba -r %d -y -i %s -i %s -lavfi paletteuse=dither=bayer %s", Integer.valueOf(this.l), Integer.valueOf(this.f3734m), Integer.valueOf(this.n), this.b, this.a, this.c);
            } else {
                String str3 = this.f;
                if (str3 != null) {
                    str2 = String.format(Locale.US, "ffmpeg -y -i %s -i %s -i %s -filter_complex [2:v]scale=w=%d:h=%d[o0];[0:v][o0]overlay=x=%d-w/2:y=%d-h/2[o1];[o1][1:v]paletteuse -f gif %s", this.b, this.a, str3, Integer.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(this.i), Integer.valueOf(this.j), this.c);
                } else {
                    str2 = String.format(Locale.US, "ffmpeg -y -i %s -i %s -lavfi paletteuse -f gif %s", this.b, this.a, this.c);
                }
            }
            int iExecuteFFmpegCommand2 = TEVideoUtils.executeFFmpegCommand(str2, null);
            VECommonCallback vECommonCallback2 = this.d;
            if (vECommonCallback2 != null) {
                vECommonCallback2.onCallback(MessageConstant.MessageType.MESSAGE_DATA, iExecuteFFmpegCommand2, 0.0f, "ffmepg convert to gif");
            }
            if (this.k) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(this.b))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clear raw data:");
                    sb.append(this.b);
                    C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(this.a))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("clear palette:");
                    sb2.append(this.a);
                    C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb2));
                }
            }
            this.e = false;
            return;
        }
        VECommonCallback vECommonCallback3 = this.d;
        if (vECommonCallback3 != null) {
            vECommonCallback3.onCallback(MessageConstant.MessageType.MESSAGE_DATA, -205, 0.0f, "File is empty or running");
        }
    }

    public final void LIZ(String str) {
        this.c = str;
        if (TextUtils.isEmpty(str)) {
            this.a = null;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        String str2 = this.c;
        sb.append(str2.substring(0, str2.lastIndexOf(".")));
        sb.append(".png");
        this.a = StringBuilderCache.release(sb);
    }
}
