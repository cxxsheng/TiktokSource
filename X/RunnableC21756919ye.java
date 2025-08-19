package X;

import android.text.TextUtils;
import com.byted.cast.proxy.CastProxyMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.logging.Level;
import javax.net.ssl.SSLException;
import org.nanohttpd.protocols.http.NanoHTTPD;
import org.nanohttpd.protocols.http.request.Method;
import org.nanohttpd.protocols.http.response.Response;
import org.nanohttpd.protocols.http.response.Status;

/* renamed from: X.19ye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21756919ye implements Runnable {
    public CallbackRunnable _d_p;
    public final NanoHTTPD a;
    public final InputStream b;
    public final Socket c;

    /* JADX WARN: Type inference failed for: r1v3, types: [X.19yc] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.19xT] */
    @Override // java.lang.Runnable
    public final void run() throws IOException {
        final OutputStream outputStream = null;
        try {
            try {
                outputStream = this.c.getOutputStream();
                ((C21757419yj) this.a.getTempFileManagerFactory()).getClass();
                final ?? r3 = new InterfaceC21749819xV() { // from class: X.19xT
                    public final List<InterfaceC21749719xU> LIZ;

                    {
                        File file = new File(System.getProperty("java.io.tmpdir"));
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        this.LIZ = new ArrayList();
                    }

                    @Override // X.InterfaceC21749819xV
                    public final void clear() {
                        Iterator it = ((ArrayList) this.LIZ).iterator();
                        while (it.hasNext()) {
                            try {
                                ((InterfaceC21749719xU) it.next()).delete();
                            } catch (Exception e) {
                                NanoHTTPD.LOG.log(Level.WARNING, "could not delete file ", (Throwable) e);
                            }
                        }
                        ((ArrayList) this.LIZ).clear();
                    }
                };
                final NanoHTTPD nanoHTTPD = this.a;
                final InputStream inputStream = this.b;
                final InetAddress inetAddress = this.c.getInetAddress();
                final Socket socket = this.c;
                ?? r1 = new InterfaceC2176731A0u(nanoHTTPD, r3, inputStream, outputStream, inetAddress, socket) { // from class: X.19yc
                    public final NanoHTTPD LIZ;
                    public final InterfaceC21749819xV LIZIZ;
                    public final OutputStream LIZJ;
                    public final BufferedInputStream LIZLLL;
                    public int LJ;
                    public int LJFF;
                    public String LJI;
                    public Method LJII;
                    public Map<String, List<String>> LJIIIIZZ;
                    public Map<String, String> LJIIIZ;
                    public C027R LJIIJ;
                    public final String LJIIJJI;
                    public String LJIIL;
                    public String LJIILIIL;
                    public final Socket LJIILJJIL;

                    @Override // X.InterfaceC2176731A0u
                    public final Socket LIZ() {
                        return this.LJIILJJIL;
                    }

                    @Override // X.InterfaceC2176731A0u
                    public final String LIZIZ() {
                        return this.LJIILIIL;
                    }

                    @Override // X.InterfaceC2176731A0u
                    public final Map<String, String> getHeaders() {
                        return this.LJIIIZ;
                    }

                    @Override // X.InterfaceC2176731A0u
                    public final String getUri() {
                        return this.LJI;
                    }

                    /* JADX WARN: Type inference failed for: r1v29, types: [X.027R] */
                    public final void LJ() throws IOException {
                        byte[] bArr;
                        boolean z;
                        Response responseHandle = null;
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                bArr = new byte[8192];
                                                z = false;
                                                this.LJ = 0;
                                                this.LJFF = 0;
                                                this.LIZLLL.mark(8192);
                                            } catch (SocketTimeoutException e) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("SocketTimeoutException: ");
                                                sb.append(e);
                                                String strRelease = StringBuilderCache.release(sb);
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("request is ");
                                                sb2.append(this.LJIILIIL);
                                                CastProxyMonitor.getInstance().notifyError(24000015, strRelease, StringBuilderCache.release(sb2));
                                                throw e;
                                            }
                                        } catch (SSLException e2) {
                                            Status status = Status.INTERNAL_ERROR;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("SSL PROTOCOL FAILURE: ");
                                            sb3.append(e2.getMessage());
                                            Response.LJIIJ(status, "text/plain", StringBuilderCache.release(sb3)).LJIILJJIL(this.LIZJ);
                                            NanoHTTPD.safeClose(this.LIZJ);
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("SSLException: ");
                                            sb4.append(e2);
                                            String strRelease2 = StringBuilderCache.release(sb4);
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("request is ");
                                            sb5.append(this.LJIILIIL);
                                            CastProxyMonitor.getInstance().notifyError(24000016, strRelease2, StringBuilderCache.release(sb5));
                                        }
                                    } catch (SocketException e3) {
                                        if (!"NanoHttpd Shutdown".equals(e3.getMessage())) {
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append("SocketException: ");
                                            sb6.append(e3);
                                            String strRelease3 = StringBuilderCache.release(sb6);
                                            StringBuilder sb7 = StringBuilderCache.get();
                                            sb7.append("request is ");
                                            sb7.append(this.LJIILIIL);
                                            CastProxyMonitor.getInstance().notifyError(24000014, strRelease3, StringBuilderCache.release(sb7));
                                        }
                                        throw e3;
                                    }
                                } catch (IOException e4) {
                                    Status status2 = Status.INTERNAL_ERROR;
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("SERVER INTERNAL ERROR: IOException: ");
                                    sb8.append(e4.getMessage());
                                    Response.LJIIJ(status2, "text/plain", StringBuilderCache.release(sb8)).LJIILJJIL(this.LIZJ);
                                    NanoHTTPD.safeClose(this.LIZJ);
                                    StringBuilder sb9 = StringBuilderCache.get();
                                    sb9.append("IOException: ");
                                    sb9.append(e4);
                                    String strRelease4 = StringBuilderCache.release(sb9);
                                    StringBuilder sb10 = StringBuilderCache.get();
                                    sb10.append("request is ");
                                    sb10.append(this.LJIILIIL);
                                    CastProxyMonitor.getInstance().notifyError(24000017, strRelease4, StringBuilderCache.release(sb10));
                                }
                            } catch (NanoHTTPD.ResponseException e5) {
                                Response.LJIIJ(e5.getStatus(), "text/plain", e5.getMessage()).LJIILJJIL(this.LIZJ);
                                NanoHTTPD.safeClose(this.LIZJ);
                                StringBuilder sb11 = StringBuilderCache.get();
                                sb11.append("ResponseException: ");
                                sb11.append(e5);
                                String strRelease5 = StringBuilderCache.release(sb11);
                                StringBuilder sb12 = StringBuilderCache.get();
                                sb12.append("request is ");
                                sb12.append(this.LJIILIIL);
                                CastProxyMonitor.getInstance().notifyError(24000018, strRelease5, StringBuilderCache.release(sb12));
                            }
                            try {
                                int i = this.LIZLLL.read(bArr, 0, 8192);
                                if (i == -1) {
                                    NanoHTTPD.safeClose(this.LIZLLL);
                                    NanoHTTPD.safeClose(this.LIZJ);
                                    throw new SocketException("NanoHttpd Shutdown");
                                }
                                while (i > 0) {
                                    int i2 = this.LJFF + i;
                                    this.LJFF = i2;
                                    int iLJFF = LJFF(i2, bArr);
                                    this.LJ = iLJFF;
                                    if (iLJFF > 0) {
                                        break;
                                    }
                                    BufferedInputStream bufferedInputStream = this.LIZLLL;
                                    int i3 = this.LJFF;
                                    i = bufferedInputStream.read(bArr, i3, 8192 - i3);
                                }
                                if (this.LJ < this.LJFF) {
                                    this.LIZLLL.reset();
                                    this.LIZLLL.skip(this.LJ);
                                }
                                this.LJIIIIZZ = new HashMap();
                                Map<String, String> map = this.LJIIIZ;
                                if (map == null) {
                                    this.LJIIIZ = new HashMap();
                                } else {
                                    ((HashMap) map).clear();
                                }
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.LJFF)));
                                HashMap map2 = new HashMap();
                                LIZJ(bufferedReader, map2, this.LJIIIIZZ, this.LJIIIZ);
                                String str = this.LJIIJJI;
                                if (str != null) {
                                    ((HashMap) this.LJIIIZ).put("remote-addr", str);
                                    ((HashMap) this.LJIIIZ).put("http-client-ip", this.LJIIJJI);
                                }
                                Method methodLookup = Method.lookup((String) map2.get("method"));
                                this.LJII = methodLookup;
                                if (methodLookup != null) {
                                    this.LJI = (String) map2.get("uri");
                                    this.LJIIJ = new Iterable<String>(this.LJIIIZ) { // from class: X.027R
                                        public final HashMap<String, String> a = new HashMap<>();
                                        public final ArrayList<C2422521Jln> b = new ArrayList<>();

                                        @Override // java.lang.Iterable
                                        public final Iterator<String> iterator() {
                                            return this.a.keySet().iterator();
                                        }

                                        public final void LIZ(Response response) {
                                            Iterator<C2422521Jln> it = this.b.iterator();
                                            while (it.hasNext()) {
                                                it.next().getClass();
                                                ((ArrayList) response.j).add(String.format("%s=%s; expires=%s", null, null, null));
                                            }
                                        }

                                        {
                                            String str2 = map.get("cookie");
                                            if (str2 != null) {
                                                for (String str3 : str2.split(";")) {
                                                    String[] strArrSplit = str3.trim().split("=");
                                                    if (strArrSplit.length == 2) {
                                                        this.a.put(strArrSplit[0], strArrSplit[1]);
                                                    }
                                                }
                                            }
                                        }
                                    };
                                    String str2 = (String) ((HashMap) this.LJIIIZ).get("connection");
                                    if ("HTTP/1.1".equals(this.LJIIL) && (str2 == null || !str2.matches("(?i).*close.*"))) {
                                        z = true;
                                    }
                                    responseHandle = this.LIZ.handle(this);
                                    if (responseHandle != null) {
                                        if (!(responseHandle instanceof C21757619yl)) {
                                            String str3 = (String) ((HashMap) this.LJIIIZ).get("accept-encoding");
                                            LIZ(responseHandle);
                                            responseHandle.LJIJJ(this.LJII);
                                            if (str3 == null || !str3.contains("gzip")) {
                                                responseHandle.LJJ();
                                            }
                                            responseHandle.LJIJI(z);
                                            responseHandle.LJIILJJIL(this.LIZJ);
                                        }
                                        if (!z || responseHandle.LJI()) {
                                            throw new SocketException("NanoHttpd Shutdown");
                                        }
                                        return;
                                    }
                                    throw new NanoHTTPD.ResponseException(Status.INTERNAL_ERROR, "SERVER INTERNAL ERROR: Serve() returned a null response.");
                                }
                                Status status3 = Status.BAD_REQUEST;
                                StringBuilder sb13 = StringBuilderCache.get();
                                sb13.append("BAD REQUEST: Syntax error. HTTP verb ");
                                sb13.append((String) map2.get("method"));
                                sb13.append(" unhandled.");
                                throw new NanoHTTPD.ResponseException(status3, StringBuilderCache.release(sb13));
                            } catch (SSLException e6) {
                                throw e6;
                            } catch (IOException unused) {
                                NanoHTTPD.safeClose(this.LIZLLL);
                                NanoHTTPD.safeClose(this.LIZJ);
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                        } finally {
                            NanoHTTPD.safeClose(null);
                            this.LIZIZ.clear();
                        }
                    }

                    public static int LJFF(int i, byte[] bArr) {
                        int i2;
                        int i3 = 0;
                        while (true) {
                            int i4 = i3 + 1;
                            if (i4 >= i) {
                                return 0;
                            }
                            byte b = bArr[i3];
                            if (b == 13) {
                                if (bArr[i4] == 10 && (i2 = i3 + 3) < i && bArr[i3 + 2] == 13 && bArr[i2] == 10) {
                                    return i3 + 4;
                                }
                            } else if (b == 10 && bArr[i4] == 10) {
                                return i3 + 2;
                            }
                            i3 = i4;
                        }
                    }

                    public static void LIZLLL(String str, Map map) {
                        String strTrim;
                        String strDecodePercent;
                        if (str == null) {
                            return;
                        }
                        StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
                        while (stringTokenizer.hasMoreTokens()) {
                            String strNextToken = stringTokenizer.nextToken();
                            int iIndexOf = strNextToken.indexOf(61);
                            if (iIndexOf >= 0) {
                                strTrim = NanoHTTPD.decodePercent(strNextToken.substring(0, iIndexOf)).trim();
                                strDecodePercent = NanoHTTPD.decodePercent(strNextToken.substring(iIndexOf + 1));
                            } else {
                                strTrim = NanoHTTPD.decodePercent(strNextToken).trim();
                                strDecodePercent = "";
                            }
                            List arrayList = (List) map.get(strTrim);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                map.put(strTrim, arrayList);
                            }
                            arrayList.add(strDecodePercent);
                        }
                    }

                    public final void LIZJ(BufferedReader bufferedReader, Map<String, String> map, Map<String, List<String>> map2, Map<String, String> map3) throws IOException, NanoHTTPD.ResponseException {
                        String strDecodePercent;
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                return;
                            }
                            StringBuilder sb = new StringBuilder();
                            if (!TextUtils.isEmpty(line)) {
                                sb.append(line);
                                sb.append("\n");
                            }
                            StringTokenizer stringTokenizer = new StringTokenizer(line);
                            if (!stringTokenizer.hasMoreTokens()) {
                                String line2 = bufferedReader.readLine();
                                while (line2 != null && !line2.trim().isEmpty()) {
                                    sb.append(line2);
                                    sb.append("\n");
                                    line2 = bufferedReader.readLine();
                                }
                                this.LJIILIIL = sb.toString();
                                throw new NanoHTTPD.ResponseException(Status.BAD_REQUEST, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
                            }
                            HashMap map4 = (HashMap) map;
                            map4.put("method", stringTokenizer.nextToken());
                            if (!stringTokenizer.hasMoreTokens()) {
                                String line3 = bufferedReader.readLine();
                                while (line3 != null && !line3.trim().isEmpty()) {
                                    sb.append(line3);
                                    sb.append("\n");
                                    line3 = bufferedReader.readLine();
                                }
                                this.LJIILIIL = sb.toString();
                                throw new NanoHTTPD.ResponseException(Status.BAD_REQUEST, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
                            }
                            String strNextToken = stringTokenizer.nextToken();
                            NanoHTTPD.decodePercent(strNextToken);
                            int iIndexOf = strNextToken.indexOf(63);
                            if (iIndexOf >= 0) {
                                LIZLLL(strNextToken.substring(iIndexOf + 1), map2);
                                strDecodePercent = NanoHTTPD.decodePercent(strNextToken.substring(0, iIndexOf));
                            } else {
                                strDecodePercent = NanoHTTPD.decodePercent(strNextToken);
                            }
                            if (stringTokenizer.hasMoreTokens()) {
                                this.LJIIL = stringTokenizer.nextToken();
                            } else {
                                this.LJIIL = "HTTP/1.1";
                                NanoHTTPD.LOG.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
                            }
                            String line4 = bufferedReader.readLine();
                            while (line4 != null && !line4.trim().isEmpty()) {
                                sb.append(line4);
                                sb.append("\n");
                                int iIndexOf2 = line4.indexOf(58);
                                if (iIndexOf2 >= 0) {
                                    map3.put(line4.substring(0, iIndexOf2).trim().toLowerCase(Locale.US), line4.substring(iIndexOf2 + 1).trim());
                                }
                                line4 = bufferedReader.readLine();
                            }
                            map4.put("uri", strDecodePercent);
                            this.LJIILIIL = sb.toString();
                        } catch (IOException e) {
                            Status status = Status.INTERNAL_ERROR;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("SERVER INTERNAL ERROR: IOException: ");
                            sb2.append(e.getMessage());
                            throw new NanoHTTPD.ResponseException(status, StringBuilderCache.release(sb2), e);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:20:0x008c  */
                    {
                        /*
                            r11 = this;
                            r11.<init>()
                            r11.LIZ = r12
                            r11.LIZIZ = r13
                            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream
                            r0 = 8192(0x2000, float:1.14794E-41)
                            r1.<init>(r14, r0)
                            r11.LIZLLL = r1
                            r11.LIZJ = r15
                            r6 = r16
                            if (r6 == 0) goto L73
                            boolean r0 = r6.isLoopbackAddress()
                            if (r0 != 0) goto L91
                            boolean r0 = r6.isAnyLocalAddress()
                            if (r0 != 0) goto L91
                            r2 = 102400(0x19000, float:1.43493E-40)
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
                            if (r0 != 0) goto L8c
                            r1 = 0
                            java.lang.Object[] r7 = new java.lang.Object[r1]
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
                            if (r0 != 0) goto L8c
                            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
                            r2.<init>()
                            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
                            java.lang.String r0 = "()Ljava/lang/String;"
                            r9.<init>(r1, r0)
                            r0 = 1514656862(0x5a47d45e, float:1.40617551E16)
                            r9.setHashTokenValue(r0)
                            r0 = 1
                            r9.psm = r0
                            r3 = 102400(0x19000, float:1.43493E-40)
                            java.lang.String r4 = "java/net/InetAddress"
                            java.lang.String r5 = "getHostAddress"
                            java.lang.String r8 = "java.lang.String"
                            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
                            boolean r0 = r1.isIntercept()
                            if (r0 == 0) goto L7f
                            java.lang.String r4 = "java/net/InetAddress"
                            java.lang.String r5 = "getHostAddress"
                            java.lang.Object r8 = r1.getReturnValue()
                            r10 = 0
                            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
                            java.lang.Object r8 = r1.getReturnValue()
                            java.lang.String r8 = (java.lang.String) r8
                        L6e:
                            r8.toString()
                        L71:
                            r11.LJIIJJI = r8
                        L73:
                            java.util.HashMap r0 = new java.util.HashMap
                            r0.<init>()
                            r11.LJIIIZ = r0
                            r0 = r17
                            r11.LJIILJJIL = r0
                            return
                        L7f:
                            java.lang.String r8 = r6.getHostAddress()
                            java.lang.String r4 = "java/net/InetAddress"
                            java.lang.String r5 = "getHostAddress"
                            r10 = 1
                            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
                            goto L6e
                        L8c:
                            java.lang.String r8 = r6.getHostAddress()
                            goto L6e
                        L91:
                            java.lang.String r8 = "127.0.0.1"
                            goto L71
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C21756719yc.<init>(org.nanohttpd.protocols.http.NanoHTTPD, X.19xT, java.io.InputStream, java.io.OutputStream, java.net.InetAddress, java.net.Socket):void");
                    }
                };
                while (!this.c.isClosed()) {
                    r1.LJ();
                }
            } catch (Exception e) {
                if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                    NanoHTTPD.LOG.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
                }
            }
        } finally {
            NanoHTTPD.safeClose(outputStream);
            NanoHTTPD.safeClose(this.b);
            NanoHTTPD.safeClose(this.c);
            ((C21419418lJ) this.a.asyncRunner).LIZ(this);
        }
    }

    public RunnableC21756919ye(NanoHTTPD nanoHTTPD, InputStream inputStream, Socket socket) {
        this.a = nanoHTTPD;
        this.b = inputStream;
        this.c = socket;
    }
}
