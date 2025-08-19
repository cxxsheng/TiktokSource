package com.byted.cast.linkcommon.cybergarage.http;

import com.byted.cast.common.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.StringTokenizer;

/* loaded from: classes43.dex */
public class HTTPStatus {
    public int statusCode;
    public String version = "";
    public String reasonPhrase = "";

    public static final String code2String(int i) {
        return i != 100 ? i != 200 ? i != 206 ? i != 400 ? i != 404 ? i != 412 ? i != 416 ? i != 500 ? "" : "Internal Server Error" : "Invalid Range" : "Precondition Failed" : "Not Found" : "Bad Request" : "Partial Content" : "OK" : "Continue";
    }

    public static final boolean isSuccessful(int i) {
        return 200 <= i && i < 300;
    }

    public String getReasonPhrase() {
        return this.reasonPhrase;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getVersion() {
        return this.version;
    }

    public HTTPStatus() {
        setVersion("");
        setStatusCode(0);
        setReasonPhrase("");
    }

    public boolean isSuccessful() {
        return isSuccessful(getStatusCode());
    }

    public void setReasonPhrase(String str) {
        this.reasonPhrase = str;
    }

    public void setStatusCode(int i) {
        this.statusCode = i;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public HTTPStatus(String str) throws NumberFormatException {
        set(str);
    }

    public void set(String str) throws NumberFormatException {
        int i;
        if (str == null) {
            setVersion(HTTP.VERSION);
            setStatusCode(LivePhotoEditExperiments.DEFAULT);
            setReasonPhrase(code2String(LivePhotoEditExperiments.DEFAULT));
            return;
        }
        try {
            StringTokenizer stringTokenizer = new StringTokenizer(str, " ");
            if (!stringTokenizer.hasMoreTokens()) {
                return;
            }
            setVersion(stringTokenizer.nextToken().trim());
            if (!stringTokenizer.hasMoreTokens()) {
                return;
            }
            try {
                i = Integer.parseInt(stringTokenizer.nextToken());
            } catch (Exception unused) {
                i = 0;
            }
            setStatusCode(i);
            String strRelease = "";
            while (stringTokenizer.hasMoreTokens()) {
                if (strRelease.length() >= 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(" ");
                    strRelease = StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(stringTokenizer.nextToken());
                strRelease = StringBuilderCache.release(sb2);
            }
            setReasonPhrase(strRelease.trim());
        } catch (Exception e) {
            Logger.e(e.getMessage());
        }
    }

    public HTTPStatus(String str, int i, String str2) {
        setVersion(str);
        setStatusCode(i);
        setReasonPhrase(str2);
    }
}
