package X;

import com.bytedance.im.core.model.Attachment;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14tF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20449414tF implements IMProxyAttachment {
    public final Attachment LIZ;

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final String getDisplayType() {
        return this.LIZ.getDisplayType();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final Map<String, String> getExt() {
        return this.LIZ.getExt();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final String getHash() {
        return this.LIZ.getHash();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final long getLength() {
        return this.LIZ.getLength();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final String getLocalPath() {
        return this.LIZ.getLocalPath();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final int getStatus() {
        return this.LIZ.getStatus();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final String getType() {
        return this.LIZ.getType();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final int getUploadProgress() {
        return this.LIZ.getUploadProgress();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final String getUri() {
        return this.LIZ.getUri();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final String getVid() {
        return this.LIZ.getVid();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final String getMimeType() {
        String mimeType = this.LIZ.getMimeType();
        Intrinsics.checkNotNullExpressionValue(mimeType, "getMimeType(...)");
        return mimeType;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final String getMsgUuid() {
        String msgUuid = this.LIZ.getMsgUuid();
        if (msgUuid == null) {
            return "";
        }
        return msgUuid;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final void setCoverUri(String str) {
        this.LIZ.setCoverUri(str);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final void setDisplayType(String str) {
        this.LIZ.setDisplayType(str);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final void setExt(Map<String, String> map) {
        this.LIZ.setExt(map);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final void setLength(long j) {
        this.LIZ.setLength(j);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final void setStatus(int i) {
        this.LIZ.setStatus(i);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final void setUploadProgress(int i) {
        this.LIZ.setUploadProgress(i);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final void setUri(String str) {
        this.LIZ.setUri(str);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final void setVid(String str) {
        this.LIZ.setVid(str);
    }

    public C20449414tF(Attachment attachment) {
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        this.LIZ = attachment;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final void setHash(String hash) {
        Intrinsics.checkNotNullParameter(hash, "hash");
        this.LIZ.setHash(hash);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final void setLocalPath(String localPath) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        this.LIZ.setLocalPath(localPath);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final void setMimeType(String mimeType) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        this.LIZ.setMimeType(mimeType);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final void setMsgUuid(String msgUuid) {
        Intrinsics.checkNotNullParameter(msgUuid, "msgUuid");
        this.LIZ.setMsgUuid(msgUuid);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment
    public final void setType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ.setType(type);
    }
}
