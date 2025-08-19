package X;

import com.GlobalProxyLancet;
import com.adobe.xmp.XMPException;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.searchabilitymanager.client.model.AttributeSet;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: X.1Hsq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375931Hsq implements C1A34 {
    public final Map LIZ = new HashMap();
    public final Map LIZIZ = new HashMap();
    public final Map LIZJ = new HashMap();
    public final Pattern LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[/*?\\[\\]]");

    public C2375931Hsq() {
        try {
            LJFF();
            LJ();
        } catch (XMPException unused) {
            throw new RuntimeException("The XMPSchemaRegistry cannot be initialized!");
        }
    }

    public final synchronized String LIZ(String str) {
        return (String) this.LIZ.get(str);
    }

    public final synchronized String LIZIZ(String str) {
        if (str != null) {
            if (!str.endsWith(Constants.COLON_SEPARATOR)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(Constants.COLON_SEPARATOR);
                str = StringBuilderCache.release(sb);
            }
        }
        return (String) ((HashMap) this.LIZIZ).get(str);
    }

    public final void LJFF() {
        LIZLLL("http://www.w3.org/XML/1998/namespace", "xml");
        LIZLLL("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "rdf");
        LIZLLL("http://purl.org/dc/elements/1.1/", "dc");
        LIZLLL("http://iptc.org/std/Iptc4xmpCore/1.0/xmlns/", "Iptc4xmpCore");
        LIZLLL("http://iptc.org/std/Iptc4xmpExt/2008-02-29/", "Iptc4xmpExt");
        LIZLLL("http://ns.adobe.com/DICOM/", "DICOM");
        LIZLLL("http://ns.useplus.org/ldf/xmp/1.0/", "plus");
        LIZLLL("adobe:ns:meta/", "x");
        LIZLLL("http://ns.adobe.com/iX/1.0/", "iX");
        LIZLLL("http://ns.adobe.com/xap/1.0/", "xmp");
        LIZLLL("http://ns.adobe.com/xap/1.0/rights/", "xmpRights");
        LIZLLL("http://ns.adobe.com/xap/1.0/mm/", "xmpMM");
        LIZLLL("http://ns.adobe.com/xap/1.0/bj/", "xmpBJ");
        LIZLLL("http://ns.adobe.com/xmp/note/", "xmpNote");
        LIZLLL("http://ns.adobe.com/pdf/1.3/", "pdf");
        LIZLLL("http://ns.adobe.com/pdfx/1.3/", "pdfx");
        LIZLLL("http://www.npes.org/pdfx/ns/id/", "pdfxid");
        LIZLLL("http://www.aiim.org/pdfa/ns/schema#", "pdfaSchema");
        LIZLLL("http://www.aiim.org/pdfa/ns/property#", "pdfaProperty");
        LIZLLL("http://www.aiim.org/pdfa/ns/type#", "pdfaType");
        LIZLLL("http://www.aiim.org/pdfa/ns/field#", "pdfaField");
        LIZLLL("http://www.aiim.org/pdfa/ns/id/", "pdfaid");
        LIZLLL("http://www.aiim.org/pdfa/ns/extension/", "pdfaExtension");
        LIZLLL("http://ns.adobe.com/photoshop/1.0/", "photoshop");
        LIZLLL("http://ns.adobe.com/album/1.0/", "album");
        LIZLLL("http://ns.adobe.com/exif/1.0/", "exif");
        LIZLLL("http://cipa.jp/exif/1.0/", "exifEX");
        LIZLLL("http://ns.adobe.com/exif/1.0/aux/", "aux");
        LIZLLL("http://ns.adobe.com/tiff/1.0/", "tiff");
        LIZLLL("http://ns.adobe.com/png/1.0/", "png");
        LIZLLL("http://ns.adobe.com/jpeg/1.0/", "jpeg");
        LIZLLL("http://ns.adobe.com/jp2k/1.0/", "jp2k");
        LIZLLL("http://ns.adobe.com/camera-raw-settings/1.0/", "crs");
        LIZLLL("http://ns.adobe.com/StockPhoto/1.0/", "bmsp");
        LIZLLL("http://ns.adobe.com/creatorAtom/1.0/", "creatorAtom");
        LIZLLL("http://ns.adobe.com/asf/1.0/", "asf");
        LIZLLL("http://ns.adobe.com/xmp/wav/1.0/", "wav");
        LIZLLL("http://ns.adobe.com/bwf/bext/1.0/", "bext");
        LIZLLL("http://ns.adobe.com/riff/info/", "riffinfo");
        LIZLLL("http://ns.adobe.com/xmp/1.0/Script/", "xmpScript");
        LIZLLL("http://ns.adobe.com/TransformXMP/", "txmp");
        LIZLLL("http://ns.adobe.com/swf/1.0/", "swf");
        LIZLLL("http://ns.adobe.com/xmp/1.0/DynamicMedia/", "xmpDM");
        LIZLLL("http://ns.adobe.com/xmp/transient/1.0/", "xmpx");
        LIZLLL("http://ns.adobe.com/xap/1.0/t/", "xmpT");
        LIZLLL("http://ns.adobe.com/xap/1.0/t/pg/", "xmpTPg");
        LIZLLL("http://ns.adobe.com/xap/1.0/g/", "xmpG");
        LIZLLL("http://ns.adobe.com/xap/1.0/g/img/", "xmpGImg");
        LIZLLL("http://ns.adobe.com/xap/1.0/sType/Font#", "stFnt");
        LIZLLL("http://ns.adobe.com/xap/1.0/sType/Dimensions#", "stDim");
        LIZLLL("http://ns.adobe.com/xap/1.0/sType/ResourceEvent#", "stEvt");
        LIZLLL("http://ns.adobe.com/xap/1.0/sType/ResourceRef#", "stRef");
        LIZLLL("http://ns.adobe.com/xap/1.0/sType/Version#", "stVer");
        LIZLLL("http://ns.adobe.com/xap/1.0/sType/Job#", "stJob");
        LIZLLL("http://ns.adobe.com/xap/1.0/sType/ManifestItem#", "stMfs");
        LIZLLL("http://ns.adobe.com/xmp/Identifier/qual/1.0/", "xmpidq");
    }

    public final void LJ() {
        C2376011Hsy c2376011Hsy = new C2376011Hsy();
        c2376011Hsy.LJI(1536, true);
        C2376011Hsy c2376011Hsy2 = new C2376011Hsy();
        c2376011Hsy2.LJI(7680, true);
        LIZJ("http://ns.adobe.com/xap/1.0/", "Author", "http://purl.org/dc/elements/1.1/", AttributeSet.CREATOR, c2376011Hsy);
        LIZJ("http://ns.adobe.com/xap/1.0/", "Authors", "http://purl.org/dc/elements/1.1/", AttributeSet.CREATOR, null);
        LIZJ("http://ns.adobe.com/xap/1.0/", "Description", "http://purl.org/dc/elements/1.1/", MiPushMessage.KEY_DESC, null);
        LIZJ("http://ns.adobe.com/xap/1.0/", "Format", "http://purl.org/dc/elements/1.1/", "format", null);
        LIZJ("http://ns.adobe.com/xap/1.0/", "Keywords", "http://purl.org/dc/elements/1.1/", "subject", null);
        LIZJ("http://ns.adobe.com/xap/1.0/", "Locale", "http://purl.org/dc/elements/1.1/", "language", null);
        LIZJ("http://ns.adobe.com/xap/1.0/", "Title", "http://purl.org/dc/elements/1.1/", MiPushMessage.KEY_TITLE, null);
        LIZJ("http://ns.adobe.com/xap/1.0/rights/", "Copyright", "http://purl.org/dc/elements/1.1/", "rights", null);
        LIZJ("http://ns.adobe.com/pdf/1.3/", "Author", "http://purl.org/dc/elements/1.1/", AttributeSet.CREATOR, c2376011Hsy);
        LIZJ("http://ns.adobe.com/pdf/1.3/", "BaseURL", "http://ns.adobe.com/xap/1.0/", "BaseURL", null);
        LIZJ("http://ns.adobe.com/pdf/1.3/", "CreationDate", "http://ns.adobe.com/xap/1.0/", "CreateDate", null);
        LIZJ("http://ns.adobe.com/pdf/1.3/", "Creator", "http://ns.adobe.com/xap/1.0/", "CreatorTool", null);
        LIZJ("http://ns.adobe.com/pdf/1.3/", "ModDate", "http://ns.adobe.com/xap/1.0/", "ModifyDate", null);
        LIZJ("http://ns.adobe.com/pdf/1.3/", "Subject", "http://purl.org/dc/elements/1.1/", MiPushMessage.KEY_DESC, c2376011Hsy2);
        LIZJ("http://ns.adobe.com/pdf/1.3/", "Title", "http://purl.org/dc/elements/1.1/", MiPushMessage.KEY_TITLE, c2376011Hsy2);
        LIZJ("http://ns.adobe.com/photoshop/1.0/", "Author", "http://purl.org/dc/elements/1.1/", AttributeSet.CREATOR, c2376011Hsy);
        LIZJ("http://ns.adobe.com/photoshop/1.0/", "Caption", "http://purl.org/dc/elements/1.1/", MiPushMessage.KEY_DESC, c2376011Hsy2);
        LIZJ("http://ns.adobe.com/photoshop/1.0/", "Copyright", "http://purl.org/dc/elements/1.1/", "rights", c2376011Hsy2);
        LIZJ("http://ns.adobe.com/photoshop/1.0/", "Keywords", "http://purl.org/dc/elements/1.1/", "subject", null);
        LIZJ("http://ns.adobe.com/photoshop/1.0/", "Marked", "http://ns.adobe.com/xap/1.0/rights/", "Marked", null);
        LIZJ("http://ns.adobe.com/photoshop/1.0/", "Title", "http://purl.org/dc/elements/1.1/", MiPushMessage.KEY_TITLE, c2376011Hsy2);
        LIZJ("http://ns.adobe.com/photoshop/1.0/", "WebStatement", "http://ns.adobe.com/xap/1.0/rights/", "WebStatement", null);
        LIZJ("http://ns.adobe.com/tiff/1.0/", "Artist", "http://purl.org/dc/elements/1.1/", AttributeSet.CREATOR, c2376011Hsy);
        LIZJ("http://ns.adobe.com/tiff/1.0/", "Copyright", "http://purl.org/dc/elements/1.1/", "rights", null);
        LIZJ("http://ns.adobe.com/tiff/1.0/", "DateTime", "http://ns.adobe.com/xap/1.0/", "ModifyDate", null);
        LIZJ("http://ns.adobe.com/tiff/1.0/", "ImageDescription", "http://purl.org/dc/elements/1.1/", MiPushMessage.KEY_DESC, null);
        LIZJ("http://ns.adobe.com/tiff/1.0/", "Software", "http://ns.adobe.com/xap/1.0/", "CreatorTool", null);
        LIZJ("http://ns.adobe.com/png/1.0/", "Author", "http://purl.org/dc/elements/1.1/", AttributeSet.CREATOR, c2376011Hsy);
        LIZJ("http://ns.adobe.com/png/1.0/", "Copyright", "http://purl.org/dc/elements/1.1/", "rights", c2376011Hsy2);
        LIZJ("http://ns.adobe.com/png/1.0/", "CreationTime", "http://ns.adobe.com/xap/1.0/", "CreateDate", null);
        LIZJ("http://ns.adobe.com/png/1.0/", "Description", "http://purl.org/dc/elements/1.1/", MiPushMessage.KEY_DESC, c2376011Hsy2);
        LIZJ("http://ns.adobe.com/png/1.0/", "ModificationTime", "http://ns.adobe.com/xap/1.0/", "ModifyDate", null);
        LIZJ("http://ns.adobe.com/png/1.0/", "Software", "http://ns.adobe.com/xap/1.0/", "CreatorTool", null);
        LIZJ("http://ns.adobe.com/png/1.0/", "Title", "http://purl.org/dc/elements/1.1/", MiPushMessage.KEY_TITLE, c2376011Hsy2);
    }

    public final synchronized String LIZLLL(String str, String str2) {
        C2375831Hsg.LIZJ(str);
        if (str2 != null && str2.length() != 0) {
            if (str2.charAt(str2.length() - 1) != ':') {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(':');
                str2 = StringBuilderCache.release(sb);
            }
            if (C2372591HnS.LIZLLL(str2.substring(0, str2.length() - 1))) {
                String str3 = (String) this.LIZ.get(str);
                String str4 = (String) this.LIZIZ.get(str2);
                if (str3 != null) {
                    return str3;
                }
                if (str4 != null) {
                    String strRelease = str2;
                    int i = 1;
                    while (this.LIZIZ.containsKey(strRelease)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str2.substring(0, str2.length() - 1));
                        sb2.append("_");
                        sb2.append(i);
                        sb2.append("_:");
                        strRelease = StringBuilderCache.release(sb2);
                        i++;
                    }
                    str2 = strRelease;
                }
                this.LIZIZ.put(str2, str);
                this.LIZ.put(str, str2);
                return str2;
            }
            throw new XMPException("The prefix is a bad XML name", 201);
        }
        throw new XMPException("Empty prefix", 4);
    }

    public final synchronized void LIZJ(String str, String str2, final String str3, final String str4, C2376011Hsy c2376011Hsy) {
        final C2376011Hsy c2376011Hsy2;
        C2375831Hsg.LIZJ(str);
        C2375831Hsg.LIZIZ(str2);
        C2375831Hsg.LIZJ(str3);
        C2375831Hsg.LIZIZ(str4);
        if (c2376011Hsy == null) {
            c2376011Hsy2 = new C2376011Hsy();
        } else {
            c2376011Hsy2 = new C2376011Hsy(C2375921Hsp.LJIIIIZZ(new C2375991Hsw(c2376011Hsy.LIZ), null).LIZ);
        }
        if (!this.LIZLLL.matcher(str2).find() && !this.LIZLLL.matcher(str4).find()) {
            String strLIZ = LIZ(str);
            final String strLIZ2 = LIZ(str3);
            if (strLIZ != null) {
                if (strLIZ2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZ);
                    sb.append(str2);
                    String strRelease = StringBuilderCache.release(sb);
                    if (!((HashMap) this.LIZJ).containsKey(strRelease)) {
                        Map map = this.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strLIZ2);
                        sb2.append(str4);
                        if (!((HashMap) map).containsKey(StringBuilderCache.release(sb2))) {
                            ((HashMap) this.LIZJ).put(strRelease, new InterfaceC2376031Ht0() { // from class: X.1EvQ
                                @Override // X.InterfaceC2376031Ht0
                                public final String LIZ() {
                                    return str4;
                                }

                                @Override // X.InterfaceC2376031Ht0
                                public final C2376011Hsy LIZIZ() {
                                    return c2376011Hsy2;
                                }

                                @Override // X.InterfaceC2376031Ht0
                                public final String getNamespace() {
                                    return str3;
                                }

                                @Override // X.InterfaceC2376031Ht0
                                public final String getPrefix() {
                                    return strLIZ2;
                                }

                                public final String toString() {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(strLIZ2);
                                    sb3.append(str4);
                                    sb3.append(" NS(");
                                    sb3.append(str3);
                                    sb3.append("), FORM (");
                                    sb3.append(c2376011Hsy2);
                                    sb3.append(")");
                                    return StringBuilderCache.release(sb3);
                                }
                            });
                        } else {
                            throw new XMPException("Actual property is already an alias, use the base property", 4);
                        }
                    } else {
                        throw new XMPException("Alias is already existing", 4);
                    }
                } else {
                    throw new XMPException("Actual namespace is not registered", 101);
                }
            } else {
                throw new XMPException("Alias namespace is not registered", 101);
            }
        } else {
            throw new XMPException("Alias and actual property names must be simple", 102);
        }
    }
}
