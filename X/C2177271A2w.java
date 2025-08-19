package X;

import org.xmlpull.v1.XmlPullParser;

/* renamed from: X.1A2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177271A2w {
    public static String LIZ(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    public static boolean LIZIZ(XmlPullParser xmlPullParser, String str) {
        if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str)) {
            return true;
        }
        return false;
    }
}
