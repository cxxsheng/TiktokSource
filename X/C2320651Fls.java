package X;

import android.text.TextUtils;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedString;
import com.bytedance.ttnet.http.RequestContext;
import com.im.platform.PlatformAbility;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioPostBufferSizeSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioUploadBufferSizeExp;
import com.ss.android.ugc.aweme.im.abtest.ABIMUploadHostOptSetting;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.RetryUploadItemCenter;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.rxupload.UploadHttpResponseException;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.IUploaderApi;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/* renamed from: X.1Fls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320651Fls {
    public InterfaceC558370LoO LIZ;
    public final int LIZIZ;

    public C2320651Fls(int i) {
        this.LIZIZ = i;
    }

    public final MultipartTypedOutput LIZ(final File file, C1745140vPB c1745140vPB) throws NoSuchAlgorithmException, IOException {
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        String strMd5Hex = DigestUtils.md5Hex(file);
        final InterfaceC558370LoO interfaceC558370LoO = this.LIZ;
        multipartTypedOutput.addPart("file", new TypedFile(file, interfaceC558370LoO) { // from class: X.1A6q
            public final File LIZ;
            public final InterfaceC558370LoO LIZIZ;
            public long LIZJ;

            @Override // com.bytedance.retrofit2.mime.TypedFile, com.bytedance.retrofit2.mime.TypedOutput
            public final void writeTo(OutputStream outputStream) throws IOException {
                byte[] bArr = new byte[4096];
                long length = this.LIZ.length();
                FileInputStream fileInputStream = new FileInputStream(this.LIZ);
                while (true) {
                    try {
                        int i = fileInputStream.read(bArr);
                        if (i != -1) {
                            outputStream.write(bArr, 0, i);
                            this.LIZJ = this.LIZJ + i;
                            InterfaceC558370LoO interfaceC558370LoO2 = this.LIZIZ;
                            if (interfaceC558370LoO2 != null) {
                                interfaceC558370LoO2.LIZIZ((int) ((r3 * 100) / length));
                            }
                        } else {
                            return;
                        }
                    } finally {
                        fileInputStream.close();
                    }
                }
            }

            {
                super(null, file);
                this.LIZIZ = interfaceC558370LoO;
                this.LIZ = file;
            }
        });
        if (strMd5Hex == null) {
            strMd5Hex = "";
        }
        multipartTypedOutput.addPart("md5", new TypedString(strMd5Hex));
        if (this.LIZIZ == 1) {
            multipartTypedOutput.addPart("file_type", new TypedString("mpeg"));
        }
        if (c1745140vPB != null) {
            multipartTypedOutput.addPart("conv_short_id", new TypedString(String.valueOf(c1745140vPB.LIZ.l.getConversationShortId())));
        }
        return multipartTypedOutput;
    }

    public final String LIZIZ(C1744820vOf c1744820vOf, String str, String str2, C1745140vPB c1745140vPB) {
        Call<String> callUpload;
        String value;
        String strBody = null;
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            if (((c1744820vOf instanceof C1745000vOx) || (c1744820vOf instanceof C1737380vCf) || (c1744820vOf instanceof C1737340vCb)) && RetryUploadItemCenter.LJIIIIZZ(c1744820vOf)) {
                IMLog.i("handle upload in the future");
                return "retry_upload";
            }
            C1745020vOz.LIZ(R.string.__res_0x7f114529, C1740710vI2.LIZJ());
            C558610Lom c558610Lom = new C558610Lom(3);
            c558610Lom.LIZ(-2L);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZLLL = "Uploader upload";
            InterfaceC558370LoO interfaceC558370LoO = this.LIZ;
            if (interfaceC558370LoO != null) {
                interfaceC558370LoO.LIZJ(c558620Lon);
            }
            return null;
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            if (!C1900090zR6.LJIILL(str)) {
                str = C1900090zR6.LJIIJ(C1740710vI2.LIZJ(), str);
            }
            File file = new File(str);
            if (file.exists() && file.length() != 0) {
                IUploaderApi iUploaderApi = (IUploaderApi) PlatformAbility.LIZIZ.getNetwork().LIZ(IUploaderApi.class, Constants.LIZ);
                boolean zBooleanValue = ((Boolean) ABIMUploadHostOptSetting.LIZ.getValue()).booleanValue();
                if (zBooleanValue) {
                    RequestContext requestContext = new RequestContext();
                    requestContext.force_handle_response = true;
                    if (((Boolean) ABIMAudioUploadBufferSizeExp.LIZ.getValue()).booleanValue()) {
                        requestContext.output_stream_buffer_size = ((Number) ABIMAudioPostBufferSizeSetting.LIZ.getValue()).intValue();
                    }
                    callUpload = iUploaderApi.upload(str2, LIZ(file, c1745140vPB), requestContext, ImApiDyeHelper.LIZ(false));
                } else {
                    callUpload = iUploaderApi.upload(str2, URI.create(str2).getHost(), LIZ(file, c1745140vPB));
                }
                SsResponse<String> ssResponseExecute = callUpload.execute();
                if (ssResponseExecute != null) {
                    if (zBooleanValue && ssResponseExecute.code() != 200) {
                        int iCode = ssResponseExecute.code();
                        String strMessage = ssResponseExecute.message();
                        List<Header> listHeaders = ssResponseExecute.headers();
                        if (listHeaders != null) {
                            for (Header header : listHeaders) {
                                if ("x-tt-logid".equalsIgnoreCase(header.getName())) {
                                    value = header.getValue();
                                    break;
                                }
                            }
                            value = "";
                        } else {
                            value = "";
                        }
                        throw new UploadHttpResponseException(iCode, strMessage, value);
                    }
                    strBody = ssResponseExecute.body();
                }
                if (TextUtils.isEmpty(strBody)) {
                    C558610Lom c558610Lom2 = new C558610Lom(3);
                    c558610Lom2.LIZ(-12L);
                    C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                    c558620Lon2.LIZLLL = "getResponse null";
                    InterfaceC558370LoO interfaceC558370LoO2 = this.LIZ;
                    if (interfaceC558370LoO2 != null) {
                        interfaceC558370LoO2.LIZJ(c558620Lon2);
                    }
                }
                return strBody;
            }
            Worker.postMain(new Runnable() { // from class: X.0K4m
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f114646);
                }
            });
            C558610Lom c558610Lom3 = new C558610Lom(3);
            c558610Lom3.LIZ(-9L);
            C558620Lon c558620Lon3 = c558610Lom3.LIZ;
            c558620Lon3.LIZLLL = "Uploader upload";
            InterfaceC558370LoO interfaceC558370LoO3 = this.LIZ;
            if (interfaceC558370LoO3 != null) {
                interfaceC558370LoO3.LIZJ(c558620Lon3);
            }
            return null;
        }
        C558610Lom c558610Lom4 = new C558610Lom(3);
        c558610Lom4.LIZ(-8L);
        C558620Lon c558620Lon4 = c558610Lom4.LIZ;
        c558620Lon4.LIZLLL = "Uploader upload";
        InterfaceC558370LoO interfaceC558370LoO4 = this.LIZ;
        if (interfaceC558370LoO4 != null) {
            interfaceC558370LoO4.LIZJ(c558620Lon4);
        }
        return null;
    }
}
